# Currency Converter

A simple Java console application for converting between Latin American currencies and US dollars, using real-time rates from the [ExchangeRate API](https://www.exchangerate-api.com/docs/java-currency-api).

## Description

This project demonstrates how to consume a public currency exchange API in Java. It features a clear menu-driven interface for converting amounts between USD, ARS, BRL, and COP. The conversion rates are retrieved live, making the results up-to-date and reliable.

## Features

- Convert between:
  - US Dollar (USD) ⇄ Argentine Peso (ARS)
  - US Dollar (USD) ⇄ Brazilian Real (BRL)
  - US Dollar (USD) ⇄ Colombian Peso (COP)
- Friendly command-line menu interface.
- Real-time currency rates from ExchangeRate API.
- Basic error handling for input and network issues.

## Project Structure

```
src/
├── controlador/
│   └── Llamado.java         # Handles API requests and retrieves conversion rates.
├── modelo/
│   └── Conversor.java       # Currency conversion logic.
├── vista/
│   └── MenuConversor.java   # User interface and menu options.
```

## Usage

1. Clone this repository and ensure you have Java installed.
2. Run the `MenuConversor` class.
3. Select your desired conversion option.
4. Enter the amount to convert.
5. View the converted result and the applied exchange rate.

## Example Output

```
****************************************************
Welcome to the Currency Converter =]
----------------------------------------------------
1) Dollar           ==> Argentine Peso
2) Argentine Peso   ==> Dollar
3) Dollar           ==> Brazilian Real
4) Brazilian Real   ==> Dollar
5) Dollar           ==> Colombian Peso
6) Colombian Peso   ==> Dollar
7) Exit
Choose a valid option:
****************************************************
Selected: Dollar ==> Argentine Peso
Enter the amount in Dollar (USD): 100
100.00 USD equals 8818.00 ARS (Rate: 88.1800)
```

## Dependencies

- [Google Gson](https://github.com/google/gson) for JSON parsing.
- Java Standard HTTP libraries.

## Configuration

- The project uses a free API key from ExchangeRate.  
  You can update the `URL_STR` constant in `Llamado.java` to use your own API key.

## Customization

You can easily add more currencies and conversion pairs by updating the menu and using supported currency codes.

## License

This project is for educational purposes. Feel free to modify and adapt it as needed.

---

**Author:**  
ArturoCCS
