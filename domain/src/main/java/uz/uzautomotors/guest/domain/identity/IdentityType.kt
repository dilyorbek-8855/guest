package uz.uzautomotors.guest.domain.identity

sealed interface IdentityType {
    data class Passport(val value: String) : IdentityType
    data class Jshshir(val value: String) : IdentityType
}