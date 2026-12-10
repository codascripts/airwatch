# AirWatch – Problem Log

## Interview Q&A


## 2026-12-05/06: Choosing a data source
- What I tried: tried using OpenAqi data. stations → German authorities → EEA → OpenAQ → you.
- What went wrong: data was not recent, and too many chains. We needed a source closer to the station
- What I decided and why: so decided to use UBA api, because the data is hourly updated and source is closer to station. UBA times are CET, not UTC(need to convert them).

## 2026-12-07: Adding PostGreSql
- created 2 tables 1 for station and other measurements
- added 1 column(id=1) and tried to access id=999 which gave error because id=999 doesn't exist

## 2026-12-08: Adding 
1. "Why did you use an enum for pollutants instead of plain strings?"
   There are exactly four pollutants my system supports, so I modelled them as an enum. With plain strings, 
   nothing stops a typo like "PM25" or "PM2.5", and I'd only find out at runtime, maybe when bad data is already in the database. 
   With an enum, only those four values exist, so a mistake is caught at compile time. It also gives me one central place to change if we ever support more pollutants.

2. "Why do you store PM2_5 in the database and not a number like the enum's position?"
3. "Why does your code use names like PM2_5 instead of the UBA's own name PM2?"
4. "Why did you write tests for something as simple as an enum?"

## 2026-12-09: Adding UBA Client get request
1.What does fetchRaw do, from start to finish?
   "fetchRaw asks the UBA server for air-quality data.
   First, it builds the web address. It takes three parts: the server address from the config file, 
   the path /measures/json, and seven details, like which station, which pollutant, which days and which hours.
   Then it sends the request. This is a GET request, which means 'please give me data'.
   The answer comes back as JSON, and Spring turns it into a Map. 
   I use a Map because the UBA uses changing names inside the data, like the station ID 802 and times like 2026-12-08 00:00:00. 
   A normal Java class needs fixed names, so it can't hold that. The values can be text, numbers or lists, so the value type is Object, which can hold anything."

2.Why does the class have timeouts?
   If the UBA server never answers, my code would wait forever. Then no more data would ever be fetched. 
   A timeout says: wait at most 20 seconds, then give up and report an error."