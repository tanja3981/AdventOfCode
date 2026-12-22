package de.tanschmi.kotlin.aoc2026

class Dec07 {
    fun step1(input: List<String>): Pair<Int,Int> {
       val coords = parseInput(input)
        return coords["SHOVEL"] ?: Pair(-1, -1)
    }

    fun step2(input: List<String>): Pair<Int,Int> {
        val coords = parseInput(input)
        val keysX = coords.keys.filter { key -> key.contains("X") }.toList()
        if(keysX.size == 1) {
           return coords[keysX.first()] ?: Pair(-1,-1)
        }
        return Pair(-1,-1)
    }

    fun parseInput(input: List<String>): Map<String, Pair<Int, Int>> {
        val coordinates = linkedMapOf<String, Pair<Int, Int>>()
        val pendingEntries = mutableListOf<String>()

        fun addCoordinate(name: String, coordinate: Pair<Int, Int>) {
            require(name !in coordinates) { "Duplicate coordinate key: $name" }
            coordinates[name] = coordinate
        }

        for (line in input) {
            val coordinateMatch = COORDINATE_ENTRY.matchEntire(line)
            if (coordinateMatch != null) {
                addCoordinate(
                    coordinateMatch.groupValues[1],
                    coordinateMatch.groupValues[2].toInt() to coordinateMatch.groupValues[3].toInt(),
                )
            } else if (FROM_ENTRY.matches(line) || BETWEEN_ENTRY.matches(line)) {
                pendingEntries.add(line)
            } else {
                throw IllegalArgumentException("Invalid coordinate entry: $line")
            }
        }

        while (pendingEntries.isNotEmpty()) {
            var resolvedAny = false
            val iterator = pendingEntries.iterator()
            while (iterator.hasNext()) {
                val line = iterator.next()
                val fromMatch = FROM_ENTRY.matchEntire(line)
                val betweenMatch = BETWEEN_ENTRY.matchEntire(line)

                val resolved = when {
                    fromMatch != null -> {
                        val destinationName = fromMatch.groupValues[1]
                        val offsetX = fromMatch.groupValues[2].toInt()
                        val offsetY = fromMatch.groupValues[3].toInt()
                        val sourceName = fromMatch.groupValues[4]
                        val source = coordinates[sourceName]
                        when {
                            source != null -> {
                                val x = Math.addExact(source.first, offsetX)
                                val y = Math.addExact(source.second, offsetY)
                                destinationName to (x to y)
                            }
                            coordinates[destinationName] != null -> {
                                val destination = coordinates.getValue(destinationName)
                                val x = Math.subtractExact(destination.first, offsetX)
                                val y = Math.subtractExact(destination.second, offsetY)
                                sourceName to (x to y)
                            }
                            else -> null
                        }
                    }
                    betweenMatch != null -> {
                        val midpointName = betweenMatch.groupValues[1]
                        val firstName = betweenMatch.groupValues[2]
                        val secondName = betweenMatch.groupValues[3]
                        val midpoint = coordinates[midpointName]
                        val first = coordinates[firstName]
                        val second = coordinates[secondName]
                        when {
                            first != null && second != null -> {
                                val xSum = first.first.toLong() + second.first.toLong()
                                val ySum = first.second.toLong() + second.second.toLong()
                                require(xSum % 2L == 0L && ySum % 2L == 0L) {
                                    "Midpoint is not an integer coordinate: $line"
                                }
                                midpointName to ((xSum / 2L).toInt() to (ySum / 2L).toInt())
                            }
                            midpoint != null && first == null && second != null -> {
                                val x = Math.toIntExact(Math.subtractExact(2L * midpoint.first, second.first.toLong()))
                                val y = Math.toIntExact(Math.subtractExact(2L * midpoint.second, second.second.toLong()))
                                firstName to (x to y)
                            }
                            midpoint != null && first != null && second == null -> {
                                val x = Math.toIntExact(Math.subtractExact(2L * midpoint.first, first.first.toLong()))
                                val y = Math.toIntExact(Math.subtractExact(2L * midpoint.second, first.second.toLong()))
                                secondName to (x to y)
                            }
                            else -> null
                        }
                    }
                    else -> error("Invalid coordinate entry: $line")
                }

                if (resolved != null) {
                    addCoordinate(resolved.first, resolved.second)
                    iterator.remove()
                    resolvedAny = true
                }
            }

            if (!resolvedAny) {
                break
            }
        }

        coordinates.putAll(resolveLinearConstraints(pendingEntries, coordinates))
        return coordinates
    }

    private fun resolveLinearConstraints(
        entries: List<String>,
        knownCoordinates: Map<String, Pair<Int, Int>>,
    ): Map<String, Pair<Int, Int>> {
        val constraints = entries.map { line ->
            val fromMatch = FROM_ENTRY.matchEntire(line)
            val betweenMatch = BETWEEN_ENTRY.matchEntire(line)
            when {
                fromMatch != null -> {
                    val coefficients = linkedMapOf<String, Int>()
                    coefficients[fromMatch.groupValues[1]] = 1
                    coefficients[fromMatch.groupValues[4]] =
                        (coefficients[fromMatch.groupValues[4]] ?: 0) - 1
                    coefficients.entries.removeIf { it.value == 0 }
                    LinearConstraint(
                        coefficients,
                        fromMatch.groupValues[2].toInt().toDouble(),
                        fromMatch.groupValues[3].toInt().toDouble(),
                    )
                }
                betweenMatch != null -> {
                    val coefficients = linkedMapOf<String, Int>()
                    coefficients[betweenMatch.groupValues[1]] = 2
                    coefficients[betweenMatch.groupValues[2]] =
                        (coefficients[betweenMatch.groupValues[2]] ?: 0) - 1
                    coefficients[betweenMatch.groupValues[3]] =
                        (coefficients[betweenMatch.groupValues[3]] ?: 0) - 1
                    coefficients.entries.removeIf { it.value == 0 }
                    LinearConstraint(coefficients, 0.0, 0.0)
                }
                else -> error("Invalid coordinate entry: $line")
            }
        }
        val variableNames = constraints
            .flatMap { it.coefficients.keys }
            .filterNot { it in knownCoordinates }
            .distinct()
        if (variableNames.isEmpty()) return emptyMap()

        val variableIndexes = variableNames.withIndex().associate { it.value to it.index }
        val columnCount = variableNames.size
        val rows = constraints.mapNotNull { constraint ->
            val row = DoubleArray(columnCount + 2)
            row[columnCount] = constraint.x
            row[columnCount + 1] = constraint.y
            for ((name, coefficient) in constraint.coefficients) {
                val known = knownCoordinates[name]
                if (known == null) {
                    row[variableIndexes.getValue(name)] += coefficient
                } else {
                    row[columnCount] -= coefficient * known.first
                    row[columnCount + 1] -= coefficient * known.second
                }
            }
            if ((0 until columnCount).any { kotlin.math.abs(row[it]) > SOLVER_EPSILON } ||
                kotlin.math.abs(row[columnCount]) > SOLVER_EPSILON ||
                kotlin.math.abs(row[columnCount + 1]) > SOLVER_EPSILON
            ) {
                row
            } else {
                null
            }
        }.toMutableList()

        val pivotRows = IntArray(columnCount) { -1 }
        var nextPivotRow = 0
        for (column in 0 until columnCount) {
            val pivotRow = (nextPivotRow until rows.size)
                .maxByOrNull { kotlin.math.abs(rows[it][column]) }
                ?: continue
            if (kotlin.math.abs(rows[pivotRow][column]) <= SOLVER_EPSILON) continue
            val pivot = rows[pivotRow][column]
            val swap = rows[nextPivotRow]
            rows[nextPivotRow] = rows[pivotRow]
            rows[pivotRow] = swap

            for (index in column until columnCount + 2) {
                rows[nextPivotRow][index] /= pivot
            }
            for (rowIndex in rows.indices) {
                if (rowIndex == nextPivotRow) continue
                val factor = rows[rowIndex][column]
                if (kotlin.math.abs(factor) <= SOLVER_EPSILON) continue
                for (index in column until columnCount + 2) {
                    rows[rowIndex][index] -= factor * rows[nextPivotRow][index]
                }
            }
            pivotRows[column] = nextPivotRow
            nextPivotRow++
            if (nextPivotRow == rows.size) break
        }

        require(rows.none { row ->
            (0 until columnCount).all { kotlin.math.abs(row[it]) <= SOLVER_EPSILON } &&
                (kotlin.math.abs(row[columnCount]) > SOLVER_EPSILON ||
                    kotlin.math.abs(row[columnCount + 1]) > SOLVER_EPSILON)
        }) {
            "Inconsistent coordinate entries: ${entries.joinToString()}"
        }

        val freeColumns = pivotRows.indices.filter { pivotRows[it] == -1 }
        val resolved = linkedMapOf<String, Pair<Int, Int>>()
        for (column in pivotRows.indices) {
            val rowIndex = pivotRows[column]
            if (rowIndex == -1) continue
            val row = rows[rowIndex]
            if (freeColumns.any { kotlin.math.abs(row[it]) > SOLVER_EPSILON }) continue
            val x = row[columnCount].toCoordinateIntOrNull() ?: continue
            val y = row[columnCount + 1].toCoordinateIntOrNull() ?: continue
            resolved[variableNames[column]] = x to y
        }
        return resolved
    }

    private fun Double.toCoordinateIntOrNull(): Int? {
        if (!isFinite()) return null
        val rounded = kotlin.math.round(this)
        if (kotlin.math.abs(this - rounded) > SOLVER_EPSILON ||
            rounded < Int.MIN_VALUE || rounded > Int.MAX_VALUE
        ) {
            return null
        }
        return rounded.toInt()
    }

    private data class LinearConstraint(
        val coefficients: Map<String, Int>,
        val x: Double,
        val y: Double,
    )

    private companion object {
        const val SOLVER_EPSILON = 1e-8
        val COORDINATE_ENTRY = Regex("""(\S+) is at (-?\d+),(-?\d+)""")
        val FROM_ENTRY = Regex("""(\S+) is ([+-]\d+),([+-]\d+) from (\S+)""")
        val BETWEEN_ENTRY = Regex("""(\S+) is between (\S+) and (\S+)""")
    }
}