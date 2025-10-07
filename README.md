# TradeMarks Search - REST API

Functionality:
- searching in a database for exact trademark
- fuzzily finding some 'nearest' trademarks

## 💎 Architecture
- SynchronizeTradeMarksTask 
- SearchController (REST API)
  - SearchFactory
  - Validator
- TradeMarkRepository
- ExceptionConfig
- Extensions (Parser, Response, TradeMark)

## API Samples (Docs)
- [Postman Public](https://www.postman.com/bumaza/workspace/tradermark-vacuumlabs) - Don't  forget to change env to live
- [Postman Team Invite](https://app.getpostman.com/join-team?invite_code=ea168c6f1c198e4720a85568494fe6cd&ws=1075f278-ba0e-4eae-8b8c-c61d7f9c7376)
- [BaseLiveURL](http://178.62.217.219:8080)


## 💡 Stack & Libraries
- [Kotlin (1.6.10)](https://newreleases.io/project/github/JetBrains/kotlin/release/v1.6.10)
- [Spring Boot (2.6.4)](https://spring.io/projects/spring-boot)
- [Simple XML](https://mvnrepository.com/artifact/org.simpleframework/simple-xml)
- [PostgreSQL](https://www.postgresql.org/)
- [Java 11](https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html)
- [Gradle 7.4.1](https\://services.gradle.org/distributions/gradle-7.4.1-bin.zip)


## Tests
Simple JUnit tests for testing functionality of parsing, and retrieving trademark data.
- XmlParserTest
  - testing XML parsing
  - testing and measure sync trademark data
- ApiTest
  - testing exact search
  - testing exact search not found
  - validation testing
  - testing search queries

## Deployment env

The [App server](http://178.62.217.219:8080/api/v1/search/types) running on Ubuntu(20.04)LTSx64 provided by Digital Ocean

The Database server is hosted on Heroku server.

Command use for unzipping all the files downloaded from ftp serve.
```
unzip '*.zip'
```

## Git Dev History (Sorry)
![gitHistory](https://github.com/vacuumlabs-interviews/3rd-round-Jozef-Budac/blob/main/screenshots/git_history.png)

## 📝 License

```
Copyright 2022 Jozef Budáč

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License. 
```