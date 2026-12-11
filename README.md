# API Automation with REST Assured

REST Assured API automation using Java and TestNG, tested against the public JSONPlaceholder API.

## Tech Stack
- Java
- REST Assured 5.5.0
- TestNG
- Maven
- Eclipse IDE

## Tests Covered
| Test | Method | Endpoint | Expected Status |
|------|--------|----------|-----------------|
| verifyGetPost | GET | /posts/1 | 200 |
| verifyCreatePost | POST | /posts | 201 |
| verifyUpdatePost | PUT | /posts/1 | 200 |
| verifyDeletePost | DELETE | /posts/1 | 200 |

Each test validates the status code and key response fields (userId, id, title).

## How to Run
1. Clone this repository
2. Open in Eclipse as a Maven project
3. Run `Task5.java` as TestNG Test

## Author
Nandhini Nagaraj
