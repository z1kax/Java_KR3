```mermaid
classDiagram
class BookingService {
-BookingRepository repository
+book(roomId, start, end, now) Booking
+isAvailable(roomId, start, end) boolean
-overlaps(existing, start, end) boolean
}
class BookingRepository {
+save(Booking)
+findByRoom(String) List
}
class Booking {
-String id
-String roomId
-LocalDateTime start
-LocalDateTime end
+duration() Duration
}
BookingService --> BookingRepository
BookingRepository *-- Booking
```