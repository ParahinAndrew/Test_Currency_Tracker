package test.currency.tracker.core.common

enum class Currency {

    USD,
    EUR,
    RUB,
    BYN;

    companion object {
        fun fromString(name: String): Currency {
            return try {
                valueOf(name.uppercase())
            } catch (e: IllegalArgumentException) {
                USD
            }
        }
    }

}

fun Currency.toSymbolsParam(): String =
    Currency.entries
        .filter { it != this }
        .joinToString(",")
