package com.slipstream.wheel

import com.slipstream.wheel.protocol.PairingKey
import com.slipstream.wheel.protocol.TypedPairing
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TypedPairingTest {
    private val stored = "ABCDEFGHIJKLMNOP"
    private val other = "SLIPSTREAMTEST22"

    private fun fingerprint(code: String) = PairingKey.hex(PairingKey.fromInput(code)!!.fingerprint)

    private fun accepted(input: String, storedCode: String?, hub: String?): TypedPairing.Accepted =
        TypedPairing.check(input, storedCode, hub) as TypedPairing.Accepted

    @Test
    fun validCodeOfAnotherHubIsAMismatch() {
        assertEquals(TypedPairing.Mismatch, TypedPairing.check(other, stored, fingerprint(stored)))
        assertEquals("the stored code typed for another hub", TypedPairing.Mismatch, TypedPairing.check(stored, stored, fingerprint(other)))
        assertEquals("nothing stored yet", TypedPairing.Mismatch, TypedPairing.check(other, null, fingerprint(stored)))
    }

    @Test
    fun matchingCodeReplacesTheStoredPairing() {
        val result = accepted("slip-stre-amte-st22", stored, fingerprint(other))
        assertEquals(other, result.key.code)
        assertTrue(result.replacesHub)
    }

    @Test
    fun retypingTheStoredCodeKeepsTheHubDetails() {
        assertFalse(accepted(stored, stored, fingerprint(stored)).replacesHub)
        assertFalse(accepted("abcd-efgh-ijkl-mnop", stored, null).replacesHub)
    }

    @Test
    fun manualPairingNeedsNoDiscoveredHub() {
        val first = accepted(other, null, null)
        assertEquals(other, first.key.code)
        assertTrue(first.replacesHub)
        assertTrue(accepted(other, stored, null).replacesHub)
    }

    @Test
    fun malformedCodeIsInvalidWithOrWithoutAHub() {
        assertEquals(TypedPairing.Invalid, TypedPairing.check("ABCD", stored, null))
        assertEquals(TypedPairing.Invalid, TypedPairing.check("ABCDEFGHIJKLMN9P", stored, fingerprint(stored)))
    }
}
