    # FX Deals Importer  - Spring Boot


    This project validates incoming FX deal requests against a CSV list of valid ISO currency codes.


    Features:
    - REST endpoint POST /api/deals accepts JSON body with fields: dealId, fromCurrency, toCurrency, dealTimestamp, amount
    - Loads currencies from `src/main/resources/currencies.csv`
    - Validates existence of currencies and amount > 1
    - Persists valid transactions to `valid_transactions` table
    - Persists invalid transactions to `invalid_transactions` table with `error_message`
    - Uses H2 embedded database so you can run the app without Docker

Test the endpoint:
     POST http://localhost:8080/api/deals -H "Content-Type: application/json" -d '{"dealId":"D-1","fromCurrency":"USD","toCurrency":"EUR","dealTimestamp":"2025-11-12T14:00:00Z","amount":1000}'
