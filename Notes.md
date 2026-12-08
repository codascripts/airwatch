# AirWatch – Problem Log

## 2026-12-05/06: Choosing a data source
- What I tried: tried using OpenAqi data. stations → German authorities → EEA → OpenAQ → you.
- What went wrong: data was not recent, and too many chains. We needed a source closer to the station
- What I decided and why: so decided to use UBA api, because the data is hourly updated and source is closer to station. UBA times are CET, not UTC(need to convert them).

## 2026-12-07: Adding PostGreSql
- created 2 tables 1 for station and other measurements
- added 1 column(id=1) and tried to access id=999 which gave error because id=999 doesn't exist

