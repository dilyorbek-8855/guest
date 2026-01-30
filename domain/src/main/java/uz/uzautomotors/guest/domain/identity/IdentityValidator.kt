package uz.uzautomotors.guest.domain.identity

object IdentityValidator {
    // AB9259150 => 2 uppercase letters + 7 digits
    private val passportRegex = Regex("^[A-Z]{2}\\d{7}$")
    private val jshshirRegex = Regex("^\\d{14}$")

    fun isValid(input: String): Boolean {
        val s = input.trim()
        return passportRegex.matches(s) || jshshirRegex.matches(s)
    }

    fun parse(input: String): IdentityType? {
        val s = input.trim()
        return when {
            passportRegex.matches(s) -> IdentityType.Passport(s)
            jshshirRegex.matches(s) -> IdentityType.Jshshir(s)
            else -> null
        }
    }
}
