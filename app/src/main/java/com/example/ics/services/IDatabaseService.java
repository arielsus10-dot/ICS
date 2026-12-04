package com.example.ics.services;

public interface IDatabaseService {

    /// Returns the user service for user-related database operations.
    /// @return the user service instance
    IUserService getUserService();

}
