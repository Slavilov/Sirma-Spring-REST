[README.md](https://github.com/user-attachments/files/24397904/README.md)
# Santa's Workshop API (Spring REST) — In-Memory Implementation

## Run
### IntelliJ
Open the folder `santa-workshop-api` as a Maven project and run:
`com.example.santaworkshop.SantaWorkshopApiApplication`

### Terminal
```bash
mvn spring-boot:run
```

Server starts on http://localhost:8080

## Quick endpoints
- GET  /api
- Gifts:
  - POST /api/gifts
  - GET  /api/gifts?status=READY&category=TOY&wrapped=true&page=0&size=10&sort=-createdAt
  - GET  /api/gifts/{id}
  - PUT  /api/gifts/{id}
  - PATCH /api/gifts/{id}/wrap
  - DELETE /api/gifts/{id}
  - GET  /api/gifts/search?query=bear
- Elves:
  - POST /api/elves
  - GET  /api/elves
  - GET  /api/elves/{id}
  - DELETE /api/elves/{id}
  - POST /api/elves/{elfId}/assign/{giftId}
- Deliveries:
  - POST  /api/deliveries
  - GET   /api/deliveries?status=PLANNED&recipientName=jo
  - PATCH /api/deliveries/{id}/status
- Stats:
  - GET /api/stats

## Notes
- Validation errors -> 400 with JSON body.
- Not found -> 404, conflicts -> 409.
