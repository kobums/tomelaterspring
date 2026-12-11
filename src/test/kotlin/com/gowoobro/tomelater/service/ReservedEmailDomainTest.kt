package com.gowoobro.tomelater.service

import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.junit.jupiter.api.Test

class ReservedEmailDomainTest {

    @Test
    fun `reserved documentation domains are rejected`() {
        assertTrue(ReservedEmailDomain.isReserved("test@example.com"))
        assertTrue(ReservedEmailDomain.isReserved("a@EXAMPLE.org"))
        assertTrue(ReservedEmailDomain.isReserved("a@mail.example.net"))
    }

    @Test
    fun `reserved tlds are rejected`() {
        assertTrue(ReservedEmailDomain.isReserved("newuser@test.local"))
        assertTrue(ReservedEmailDomain.isReserved("a@foo.test"))
        assertTrue(ReservedEmailDomain.isReserved("a@foo.invalid"))
        assertTrue(ReservedEmailDomain.isReserved("a@localhost"))
    }

    @Test
    fun `normal domains pass`() {
        assertFalse(ReservedEmailDomain.isReserved("someone@gmail.com"))
        assertFalse(ReservedEmailDomain.isReserved("someone@naver.com"))
        assertFalse(ReservedEmailDomain.isReserved("someone@myexample.com"))
        assertFalse(ReservedEmailDomain.isReserved("someone@testing.co.kr"))
    }

    @Test
    fun `addresses without a domain are treated as undeliverable`() {
        assertTrue(ReservedEmailDomain.isReserved(null))
        assertTrue(ReservedEmailDomain.isReserved("no-at-sign"))
        assertTrue(ReservedEmailDomain.isReserved("a@"))
    }
}
