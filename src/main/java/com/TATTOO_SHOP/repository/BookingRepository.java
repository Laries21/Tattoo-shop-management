package com.TATTOO_SHOP.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TATTOO_SHOP.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
