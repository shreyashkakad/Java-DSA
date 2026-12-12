## float vs. double 
1. Use double by default for almost all decimal math—whether the numbers are tiny or huge—because it
accurately stores 15–16 total digits
2. whereas float only holds 6–7 total digits before rounding off or dropping small additions (for example, 1000.0 + 0.0001 stays 1000.0 in a float).
3. Only pick float when storing millions of values (like 3D game graphics or massive sensor arrays) where cutting memory in half matters more than precision
4. Never use either for money—always use an exact decimal type (like BigDecimal or decimal) or integer cents/paise for currency.