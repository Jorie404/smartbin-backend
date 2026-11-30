# Tutorial: Manage a Smart Bin

In this tutorial, I create a bin, check its status, and update its fill level.

## 1. Start the application

In the project folder, run:

```bash
mvn spring-boot:run
```

Keep this terminal open. Use another terminal for the requests.

## 2. Create a bin

```bash
curl -i -X POST http://localhost:8080/api/bins \
  -H 'Content-Type: application/json' \
  -d '{"id":"BIN-TUTORIAL-01","fillLevel":65,"weight":20}'
```

The bin starts below both collection thresholds.

## 3. Check the bin

```bash
curl http://localhost:8080/api/bins/BIN-TUTORIAL-01
```

The response shows the bin data and whether collection is needed.

## 4. Update the bin

```bash
curl -i -X PUT http://localhost:8080/api/bins/BIN-TUTORIAL-01 \
  -H 'Content-Type: application/json' \
  -d '{"id":"BIN-TUTORIAL-01","fillLevel":85,"weight":20}'
```

Check it again:

```bash
curl http://localhost:8080/api/bins/BIN-TUTORIAL-01
```

The fill level is now above 80%, so `needsCollection` is `true`.