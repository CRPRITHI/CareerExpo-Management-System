# CareerExpo — Smart Job Fair Management System

A console-based recruitment management system for job fairs. Automates
candidate registration, live queue management, resume screening (skill
match scoring), and interview scheduling.

**Tech stack:** Java 17+, OOP, JDBC, MySQL, Collections Framework, basic
DSA (custom linked-list queue, binary search, priority queue), exception
handling, Git.

---

## 1. Project structure

```
CareerExpo/
├── src/main/java/com/careerexpo/
│   ├── Main.java                     # console entry point / menu
│   ├── model/                        # Candidate, JobOpening, Recruiter, Interview
│   ├── dao/                          # JDBC data access (DBConnection + 4 DAOs)
│   ├── service/                      # business logic layer
│   │   ├── RegistrationService.java
│   │   ├── QueueManagementService.java
│   │   ├── ResumeScreeningService.java
│   │   └── InterviewSchedulingService.java
│   ├── exception/                    # custom checked exceptions
│   └── util/                         # CustomQueue, BinarySearchUtil, ValidationUtil
├── src/main/resources/
│   ├── db.properties                 # DB connection config (edit this)
│   └── schema.sql                    # MySQL schema + sample data
├── lib/                              # put mysql-connector-j-*.jar here
└── README.md
```

## 2. How each requirement maps to the code

| Requirement              | Where |
|---------------------------|-------|
| Candidate registration    | `service/RegistrationService.java` |
| Queue management           | `util/CustomQueue.java` (hand-rolled linked-list FIFO) + `service/QueueManagementService.java` |
| Resume screening            | `service/ResumeScreeningService.java` — weighted skill-match scoring, ranking via `Comparator` |
| Interview scheduling        | `service/InterviewSchedulingService.java` — `PriorityQueue` max-heap by score + clash detection |
| Basic DSA                   | `util/CustomQueue.java` (linked list), `util/BinarySearchUtil.java` (O(log n) token lookup), `PriorityQueue` usage |
| Collections Framework       | `List`, `Set`, `Map`-free but `LinkedHashSet`, `ArrayList`, `Comparator`, streams throughout |
| JDBC + MySQL                | `dao/` package, `PreparedStatement` everywhere (SQL-injection safe) |
| Exception handling          | `exception/` package — `CareerExpoException` base + 4 specific subclasses, all checked |
| Git                          | see section 5 below |

## 3. Setup

### 3.1 Install MySQL and create the database

```bash
mysql -u root -p < src/main/resources/schema.sql
```

This creates the `careerexpo` database, all four tables, and inserts two
sample recruiters and two sample job openings so you can try screening
and scheduling immediately.

### 3.2 Configure the connection

Edit `src/main/resources/db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/careerexpo?useSSL=false&serverTimezone=UTC
db.user=root
db.password=your_password_here
```

### 3.3 Get the MySQL JDBC driver

Download `mysql-connector-j-<version>.jar` from
https://dev.mysql.com/downloads/connector/j/ and place it in `lib/`.

## 4. Build & run

Compile (from the project root, driver jar in `lib/`):

```bash
mkdir -p out
javac -cp "lib/*" -d out $(find src/main/java -name "*.java")
```

Copy resources onto the classpath so `DBConnection` can find `db.properties`:

```bash
cp src/main/resources/db.properties out/
```

Run:

```bash
java -cp "out:lib/*" com.careerexpo.Main
```

(On Windows, use `;` instead of `:` in the classpath: `-cp "out;lib/*"`.)

## 5. Suggested Git workflow

```bash
git init
git add .
git commit -m "Initial commit: CareerExpo job fair management system"
```

Suggested `.gitignore`:

```
out/
*.class
lib/*.jar
```

(Keep `db.properties` out of version control if it ever holds real
credentials — add it to `.gitignore` and commit a `db.properties.example`
instead.)

## 6. Using the app

The menu walks you through:

1. **Register new candidate** — validates email/phone, rejects duplicate
   emails, assigns a queue token, and inserts into the DB.
2. **Call next candidate from queue** — dequeues (FIFO) and marks them
   `SCREENING`.
3. **View queue status** — shows everyone waiting plus running average
   wait time.
4. **Screen a candidate against a job** — computes a 0–100 match score
   (70% skill overlap + 30% experience fit) and stores it.
5. **View ranked shortlist for a job** — sorts all candidates by score,
   highest first.
6. **Schedule interviews for a job** — shortlists by minimum score,
   builds a priority queue (best match first), and assigns back-to-back
   slots starting 9 AM, skipping any slot the recruiter already has
   booked that day.
7 / 8. List all candidates / job openings.

## 7. Notes on the resume screening algorithm

```
score = 100 * (0.70 * matchedSkills/requiredSkills + 0.30 * min(candidateExp/jobMinExp, 1))
```

This is intentionally simple and transparent so it's easy to defend in a
viva/interview: it rewards skill overlap most heavily, gives partial
credit for experience, and never penalizes over-qualification.
