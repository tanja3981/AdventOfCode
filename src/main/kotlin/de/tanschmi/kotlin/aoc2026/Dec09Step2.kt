package de.tanschmi.kotlin.aoc2026

import java.util.ArrayDeque
import kotlin.collections.indices

class Dec09Step2 : Dec09() {


    fun step2(input: List<String>): Long {
        val board = input.map { it.toCharArray() }.toTypedArray()
        var result = repairSingleCircuit(board)

        return countResult(result)
    }

    private fun repairSingleCircuit(input: Array<CharArray>): Array<CharArray> {
        val rowCount = input.size
        val colCount = input[0].size

        // Jede Richtung bekommt eine feste Zahl. Damit können zwei benachbarte
        // Zellen dieselbe Verbindung über ihre entgegengesetzten Richtungen speichern.
        val up = 0
        val right = 1
        val down = 2
        val left = 3
        val opposite = intArrayOf(down, left, up, right)

        // Eine bekannte Rohrkachel legt fest, in welche Richtungen Leitungen laufen.
        val tilePorts = mapOf(
            '|' to setOf(up, down),
            '-' to setOf(left, right),
            'F' to setOf(right, down),
            '7' to setOf(left, down),
            'L' to setOf(up, right),
            'J' to setOf(up, left)
        )

        // nodeAt[row][col] gibt die Nummer eines Knotens für diese Spielfeldposition.
        // -1 bedeutet: An dieser Position befindet sich keine freie Zelle (weil dort '#' steht).
        val nodeAt = Array(rowCount) { IntArray(colCount) { -1 } }

        // positions bildet die Knotennummer auf die ursprüngliche (Zeile, Spalte)-Position ab.
        // Beispiel: Die ersten freien Zellen bekommen die Nummern 0, 1, 2, ...
        val positions = mutableListOf<Pair<Int, Int>>()
        for (row in 0 until rowCount) {
            for (col in 0 until colCount) {
                if (input[row][col] != '#') {
                    // positions.size ist die nächste noch freie Knotennummer.
                    nodeAt[row][col] = positions.size
                    // (row to col) wird als Koordinate unter dieser Knotennummer gespeichert.
                    positions.add(row to col)
                }
            }
        }


        // edgeStart und edgeEnd speichern die beiden Endknoten jeder möglichen Leitung.
        // edgeAt ermöglicht den schnellen Zugriff auf eine Leitung von einem Knoten aus.
        // edgesAtNode enthält alle Leitungen, die an einem Knoten angeschlossen sind.
        val edgeStart = mutableListOf<Int>()
        val edgeEnd = mutableListOf<Int>()
        val edgeAt = Array(positions.size) { IntArray(4) { -1 } }
        val edgesAtNode = Array(positions.size) { mutableListOf<Int>() }

        fun addEdge(first: Int, second: Int, direction: Int) {
            // Jede waagerechte oder senkrechte Nachbarschaft wird genau einmal
            // als Leitung zwischen zwei Knoten gespeichert.
            val edge = edgeStart.size
            edgeStart.add(first)
            edgeEnd.add(second)
            edgeAt[first][direction] = edge
            edgeAt[second][opposite[direction]] = edge
            edgesAtNode[first].add(edge)
            edgesAtNode[second].add(edge)
        }

        // Es werden nur zwei Nachbarrichtungen geprüft, weil so jede Leitung
        // genau einmal entsteht: rechts und unten vom jeweils linken/oberen Knoten.
        for (node in positions.indices) {
            val (row, col) = positions[node]
            if (col + 1 < colCount && nodeAt[row][col + 1] >= 0) {
                addEdge(node, nodeAt[row][col + 1], right)
            }
            if (row + 1 < rowCount && nodeAt[row + 1][col] >= 0) {
                addEdge(node, nodeAt[row + 1][col], down)
            }
        }

        // Der Zustand jeder Leitung ist:
        // unknown = noch nicht entschieden, absent = keine Leitung, present = Leitung vorhanden.
        val unknown: Byte = -1
        val absent: Byte = 0
        val present: Byte = 1
        val initialState = ByteArray(edgeStart.size) { unknown }

        // Bekannte Kacheln setzen zwingend einzelne Leitungen auf present oder absent.
        // Zum Beispiel verlangt '|' eine Verbindung nach oben und unten, aber nicht links/rechts.
        for (node in positions.indices) {
            val (row, col) = positions[node]
            val tile = input[row][col]
            if (tile == '.') continue

            val ports = tilePorts[tile] ?: error("Unknown tile: $tile")
            for (direction in 0..3) {
                val edge = edgeAt[node][direction]
                val required = if (direction in ports) present else absent
                if (edge == -1) {
                    check(required == absent) { "Trace points outside the board or into an obstruction" }
                } else {
                    check(initialState[edge] == unknown || initialState[edge] == required) {
                        "Adjacent traces have incompatible connections"
                    }
                    initialState[edge] = required
                }
            }
        }

        fun enforceRequiredEdgeStates(state: ByteArray): Boolean {
            // Eine Leitung wird nur dann automatisch entschieden, wenn die Zahl der Anschlüsse
            // der Rest des Knotens erzwingt.
            var changed: Boolean
            do {
                changed = false
                for (node in positions.indices) {
                    var connected = 0
                    val undecided = mutableListOf<Int>()
                    for (edge in edgesAtNode[node]) {
                        if (state[edge] == present) connected++
                        if (state[edge] == unknown) undecided.add(edge)
                    }
                    if (connected > 2 || connected + undecided.size < 2) return false

                    // Zwei vorhandene Anschlüsse: Alle übrigen Anschlüsse müssen fehlen.
                    // Noch zwei Anschlüsse insgesamt: Alle bisherigen Unbekannten müssen vorhanden sein.
                    val forced = when {
                        connected == 2 -> absent
                        connected + undecided.size == 2 -> present
                        else -> unknown
                    }
                    if (forced != unknown) {
                        for (edge in undecided) {
                            state[edge] = forced
                            changed = true
                        }
                    }
                }
            } while (changed)
            return true
        }

        fun hasSmallClosedCircuit(state: ByteArray): Boolean {
            // degree[node] enthält die Anzahl der vorhandenen Leitungen an diesem Knoten.
            val degree = IntArray(positions.size)
            for (edge in edgeStart.indices) {
                if (state[edge] == present) {
                    degree[edgeStart[edge]]++
                    degree[edgeEnd[edge]]++
                }
            }

            // Komponenten im Leitungsnetz werden durchsucht. Eine geschlossene Komponente
            // mit Grad 2 an jedem Knoten darf nicht kleiner als die gesamte Lösung sein.
            val visited = BooleanArray(positions.size)
            for (start in positions.indices) {
                if (visited[start]) continue
                val pending = mutableListOf(start)
                visited[start] = true
                var componentSize = 0
                var closed = true
                while (pending.isNotEmpty()) {
                    val node = pending.removeAt(pending.lastIndex)
                    componentSize++
                    if (degree[node] != 2) closed = false
                    for (edge in edgesAtNode[node]) {
                        if (state[edge] != present) continue
                        val neighbor = if (edgeStart[edge] == node) edgeEnd[edge] else edgeStart[edge]
                        if (!visited[neighbor]) {
                            visited[neighbor] = true
                            pending.add(neighbor)
                        }
                    }
                }
                if (closed && componentSize < positions.size) return true
            }
            return false
        }

        fun couldStillConnectEverything(state: ByteArray): Boolean {
            // Auch mit den bisherigen Entscheidungen muss mindestens noch ein möglicher
            // Weg sämtliche freien Knoten erreichen.
            val visited = BooleanArray(positions.size)
            val pending = mutableListOf(0)
            visited[0] = true
            var reached = 0
            while (pending.isNotEmpty()) {
                val node = pending.removeAt(pending.lastIndex)
                reached++
                for (edge in edgesAtNode[node]) {
                    if (state[edge] == absent) continue
                    val neighbor = if (edgeStart[edge] == node) edgeEnd[edge] else edgeStart[edge]
                    if (!visited[neighbor]) {
                        visited[neighbor] = true
                        pending.add(neighbor)
                    }
                }
            }
            return reached == positions.size
        }

        fun combinations(total: Int, selected: Int): Int {
            // Binomialkoeffizient: Wie viele Möglichkeiten gibt es, selected Leitungen
            // aus total Leitungen auszuwählen?
            if (selected < 0 || selected > total) return 0
            var result = 1
            for (index in 1..selected) {
                result = result * (total - index + 1) / index
            }
            return result
        }

        // pendingStates enthält alle noch zu prüfenden Zustände.
        // Bei jedem Verzweigungspunkt wird eine Kopie des Zustands weiter untersucht.
        val pendingStates = ArrayDeque<ByteArray>()
        pendingStates.addLast(initialState)
        while (pendingStates.isNotEmpty()) {
            val state = pendingStates.removeLast()

            // Nur Zustände weiterverfolgen, die mechanisch gültig sind und noch zusammenhängend
            // bleiben können.
            if (!enforceRequiredEdgeStates(state) || hasSmallClosedCircuit(state) ||
                !couldStillConnectEverything(state)
            ) continue

            // Einen Knoten mit möglichst wenigen gültigen Auswahlmöglichkeiten suchen.
            // So wird der Suchraum für das Backtracking kleiner.
            var branchEdges: List<Int>? = null
            var branchNeeds = 0
            var fewestChoices = Int.MAX_VALUE
            for (node in positions.indices) {
                var connected = 0
                val undecided = mutableListOf<Int>()
                for (edge in edgesAtNode[node]) {
                    if (state[edge] == present) connected++
                    if (state[edge] == unknown) undecided.add(edge)
                }
                val needed = 2 - connected
                val choices = combinations(undecided.size, needed)
                if (choices > 1 && choices < fewestChoices) {
                    branchEdges = undecided
                    branchNeeds = needed
                    fewestChoices = choices
                }
            }

            if (branchEdges == null) {
                // Wenn keine Leitung mehr unbekannt ist, ist ein vollständiger gültiger Zustand gefunden.
                if (state.none { it == unknown }) {
                    // Die vorhandenen Leitungsrichtungen werden wieder in Rohrkacheln umgewandelt.
                    return Array(rowCount) { row ->
                        CharArray(colCount) { col ->
                            val node = nodeAt[row][col]
                            if (node == -1) '#'
                            else {
                                val ports = (0..3).filter { direction ->
                                    val edge = edgeAt[node][direction]
                                    edge >= 0 && state[edge] == present
                                }.toSet()
                                tilePorts.entries.firstOrNull { it.value == ports }?.key
                                    ?: error("Could not determine trace at ($row, $col)")
                            }
                        }
                    }
                }
                continue
            }

            // Alle Kombinationen mit genau der benötigten Anzahl vorhandener Anschlüsse
            // werden als neue Suchzustände angelegt.
            for (mask in 0 until (1 shl branchEdges.size)) {
                if (Integer.bitCount(mask) != branchNeeds) continue
                val nextState = state.copyOf()
                for (index in branchEdges.indices) {
                    nextState[branchEdges[index]] =
                        if (mask and (1 shl index) != 0) present else absent
                }
                pendingStates.addLast(nextState)
            }
        }
        error("Could not make all traces into one connected circuit")
    }

}