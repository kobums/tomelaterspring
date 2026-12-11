package com.gowoobro.tomelater.service

/**
 * 메일을 받을 수 없는 예약 도메인 판별 (RFC 2606 / RFC 6761).
 *
 * example.com 같은 문서용 도메인과 .test·.local 같은 예약 TLD로 메일을 보내면
 * 매번 반송(Null MX, NXDOMAIN)되어 발신 계정 평판만 깎이므로 발송 전에 거른다.
 */
object ReservedEmailDomain {

    private val RESERVED_DOMAINS = setOf("example.com", "example.net", "example.org", "localhost")
    private val RESERVED_TLDS = setOf("test", "example", "invalid", "localhost", "local")

    /** 이메일 주소의 도메인이 예약 도메인이면 true. 형식이 이상해 도메인을 못 읽어도 true. */
    fun isReserved(email: String?): Boolean {
        if (email == null) return true
        val at = email.lastIndexOf('@')
        if (at < 0 || at == email.length - 1) return true
        val domain = email.substring(at + 1).trim().lowercase().trimEnd('.')
        if (domain.isEmpty()) return true
        if (RESERVED_DOMAINS.any { domain == it || domain.endsWith(".$it") }) return true
        return domain.substringAfterLast('.') in RESERVED_TLDS
    }
}
