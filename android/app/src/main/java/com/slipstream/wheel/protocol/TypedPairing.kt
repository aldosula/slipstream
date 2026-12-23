package com.slipstream.wheel.protocol

/** What a typed pairing code means for the stored pairing. Decided before anything is saved. */
sealed interface TypedPairing {
    /** Not a pairing code at all. */
    data object Invalid : TypedPairing

    /** A valid code, but not the code of the hub it was typed for. */
    data object Mismatch : TypedPairing

    /**
     * Save [key]. When [replacesHub] is true the stored name and addresses belong to another
     * code and have to be cleared.
     */
    data class Accepted(val key: PairingKey, val replacesHub: Boolean) : TypedPairing

    companion object {
        /**
         * [hubFingerprintHex] is the fingerprint in the beacon of the hub the code was typed
         * for, or null when no hub was chosen: then any valid code is accepted.
         */
        fun check(input: String, storedCode: String?, hubFingerprintHex: String?): TypedPairing {
            val key = PairingKey.fromInput(input) ?: return Invalid
            if (hubFingerprintHex != null && PairingKey.hex(key.fingerprint) != hubFingerprintHex) return Mismatch
            return Accepted(key, replacesHub = storedCode != key.code)
        }
    }
}
