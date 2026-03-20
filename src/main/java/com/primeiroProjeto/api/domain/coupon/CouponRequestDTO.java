package com.primeiroProjeto.api.domain.coupon;

public record CouponRequestDTO(String code, Integer discount, Long valid) {
}
