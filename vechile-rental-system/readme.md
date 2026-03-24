

How to approach LLD question 

1.Gather Requirement
    -What doest the system do
    -Who Uses it
    -What can go wrong

2.Identify actors & use case
    -Customer , Admin , Store , Vehicle , Reservation , Billing , Payment

3.Core Entites
    Classes , Verbs Relationships

4.Apply Design pattern
    Strategy (billing/payment) , Singleton (System) , Repository , Factory 

5.Handle Concurrency
    -Per Vechile ReentrantLock , ConcurrentHashMap , AtomicInteger IDs

6.Define folder Structure 
    model , enums , managers , repository , strategies , system


----------------------------------------------------

Functional Req:
    1.User can Search vehicles by type , location/store and date range
    2.User can reserve a vehicle for a date range
    3.user can cancel a reservation
    4.user start a trip and submits the vehicle at the end
    5.System genrates a bill based on billing strategy(hourly/daily)
    6.User pays bill via payemt strategy (UPI/Card/Cash)
    7.Admin can add/remove vechiles from store invetory 

Non-Functional Req:

    1.No double booking - two users cannot book the same car for overlapping dates (concurrency)
    2.Extensible pricing - adding hourly billing shouldn't touch existing code (OCP)
    3.Extensible Payment - adding a new payment mode is one -class change
    
Edge Case 
    -What if the vechile is reserved but user never starts the trip
    -What if user pays partially ?
    -What if two users concurrently try to book the same car ?


Customer->Search Vechile
Customer->Create Reservation->(check availablity -> Acquire/release lock)-> Genrate Bill
Customer->Cancel Reservation->
Customer->Start Trip
Customer->Submit Vechile->Release Vehicle
Admin -> Add/remove Vechile




VechileRentalSystem : Sigleton -> Entry Point

