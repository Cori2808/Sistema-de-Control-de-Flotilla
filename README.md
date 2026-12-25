# Fleet Maintenance Control System (Client-Server, Java)

Java desktop application for **XYZ Distribuciones** to manage a vehicle fleet: register vehicles, log maintenance work and track fuel consumption. It uses a **TCP client-server architecture**: the Swing client never touches the database; it sends serialized requests to a multithreaded server, which talks to MySQL through JDBC.

> University project (Universidad Fidélitas), built with Java Swing, Sockets, JDBC and MySQL.

*Resumen en español:* aplicación de escritorio cliente-servidor para controlar la flotilla de una empresa: vehículos, mantenimientos y consumo de combustible. El cliente (Swing) se comunica por sockets TCP con un servidor multihilo que guarda los datos en MySQL.

## Features

- **Vehicles:** register vehicles (plate, brand, model, mileage) and list them. Plates are unique.
- **Maintenance:** record maintenance by vehicle (type, date, mileage at the time) and query the history.
- **Fuel:** record fuel loads (liters, total cost) and query them, newest first.
- Input validation on both client and server (required fields, lengths, date format `YYYY-MM-DD`, positive numbers).
- Server handles several clients at the same time (one thread per client).

## Screenshots

![Main window](docs/principal.png)
![Vehicles](docs/vehiculos.png)
![Maintenance](docs/mantenimientos.png)
![Fuel](docs/combustible.png)

## Architecture

```
┌────────────────────┐   Solicitud (serialized)   ┌────────────────────┐        ┌─────────┐
│  Client (Swing)    │ ─────────────────────────▶ │  Server (TCP 5000) │  JDBC  │  MySQL  │
│  View + Controller │ ◀───────────────────────── │  Handler + DAO     │ ─────▶ │ flotilla│
└────────────────────┘   Respuesta (serialized)   └────────────────────┘        └─────────┘
```

| Layer | Role |
|---|---|
| `view` | Swing windows (NetBeans GUI Builder): vehicles, maintenance, fuel |
| `controller` | Connects views to the server; parses and validates input; `ClienteSocket` handles the connection |
| `model` | Serializable entities (`Vehiculo`, `Mantenimiento`, `ConsumoCombustible`) and the protocol objects `Solicitud` / `Respuesta` |
| `server` | `ServidorTCP` accepts connections; `ManejadorCliente` processes each request in its own thread |
| `dao` / `db` | Data access with `PreparedStatement` (DAO pattern) and the JDBC connection |

**Protocol:** the client sends a `Solicitud` (operation + data) through `ObjectOutputStream`; the server replies with a `Respuesta` (success flag, message, data). Operations: `VEHICULO_REGISTRAR/LISTAR`, `MANTENIMIENTO_REGISTRAR/LISTAR`, `COMBUSTIBLE_REGISTRAR/LISTAR`.

## Tech stack

- Java (JDK 8 or later), Swing
- TCP sockets, object serialization, multithreading
- JDBC + **MySQL 8** (`mysql-connector-j`)
- MVC + DAO patterns
- NetBeans (Ant project)

## Database

Tables: `vehiculo`, `mantenimiento` (FK to vehicle), `combustible` (FK to vehicle).

## How to run

1. **Create the database.** In MySQL Workbench or the console, run:
   ```sql
   SOURCE base_datos_flotilla_xyz.sql;
   ```
   This creates `flotilla_xyz`, its tables and two sample vehicles.
2. **Configure your credentials.** Edit `ConexionBD.java` and set your own MySQL user and password (the repo ships with local placeholders).
3. **Add the MySQL driver** (`mysql-connector-j`) to the project libraries.
4. **Start the server first:** run `FlotillaServidor` (listens on port `5000`).
5. **Start the client:** run `FlotillaCliente` (can be launched several times).

The client connects to `localhost:5000` by default (see `ClienteSocket`).

## Validation rules

| Field | Rule |
|---|---|
| Plate | required, max 20 chars, unique |
| Brand / model | max 50 chars |
| Mileage | >= 0 |
| Maintenance type | required, max 50 chars |
| Date | `YYYY-MM-DD` |
| Liters / cost | > 0 |

## Concepts practiced

Client-server design, TCP sockets, serialization, multithreaded server, MVC, DAO pattern, JDBC with prepared statements, joins, exception handling, input validation, Swing GUI.

## Credits

Application icon (`3366454.png`): "Car repair icon" created by photo3idea_studio, from [Magnific](https://www.magnific.com/icons/car-maintenance).

## Author

Coralie Mathieu Vásquez, Software Development Engineering student, Universidad Fidélitas.
