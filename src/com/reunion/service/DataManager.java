package com.reunion.service;

import com.reunion.model.*;

public class DataManager {
    public GenericService<Batch> batchService = new GenericService<>();
    public GenericService<Alumni> alumniService = new GenericService<>();
    public GenericService<Event> eventService = new GenericService<>();
    public GenericService<Guest> guestService = new GenericService<>();
    public GenericService<Payment> paymentService = new GenericService<>();
    public GenericService<Participant> participantService = new GenericService<>();
    public GenericService<Expense> expenseService = new GenericService<>();
    public GenericService<IDCard> idCardService = new GenericService<>();
    public GenericService<Certificate> certificateService = new GenericService<>();
}
