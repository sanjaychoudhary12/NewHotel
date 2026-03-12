package com.Transylvania.Hotel.dto;

public class AdminStatsResponse {
    private long totalUsers;
    private long totalRooms;
    private long availableRooms;
    private long occupiedRooms;
    private long totalBookings;
    private long confirmedBookings;
    private long cancelledBookings;
    private long completedBookings;
    private long totalPayments;
    private double totalRevenue;

    public AdminStatsResponse(long totalUsers, long totalRooms,
                              long availableRooms, long occupiedRooms,
                              long totalBookings, long confirmedBookings,
                              long cancelledBookings, long completedBookings,
                              long totalPayments, double totalRevenue) {
        this.totalUsers = totalUsers;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.occupiedRooms = occupiedRooms;
        this.totalBookings = totalBookings;
        this.confirmedBookings = confirmedBookings;
        this.cancelledBookings = cancelledBookings;
        this.completedBookings = completedBookings;
        this.totalPayments = totalPayments;
        this.totalRevenue = totalRevenue;
    }

    // Getters
    public long getTotalUsers() { return totalUsers; }
    public long getTotalRooms() { return totalRooms; }
    public long getAvailableRooms() { return availableRooms; }
    public long getOccupiedRooms() { return occupiedRooms; }
    public long getTotalBookings() { return totalBookings; }
    public long getConfirmedBookings() { return confirmedBookings; }
    public long getCancelledBookings() { return cancelledBookings; }
    public long getCompletedBookings() { return completedBookings; }
    public long getTotalPayments() { return totalPayments; }
    public double getTotalRevenue() { return totalRevenue; }
}

