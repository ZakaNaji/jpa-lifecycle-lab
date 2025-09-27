# JPA Lifecycle Lab (Hibernate Internals)

Practice the *real* entity lifecycle, persistence context behavior, flush rules, lazy loading, and ID strategies.

## How to run

```bash
./mvnw spring-boot:run
# or
mvn spring-boot:run
```

By default we use **H2 in PostgreSQL mode** (sequence-friendly). To emulate MySQL/IDENTITY behavior:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

> Tip: open `application.properties` and `application-mysql.properties` to see dialiect/mode differences.

---

## Exercises (fill the TODOs in code)

### EX-1: Persisting graphs, cascade & flush
- File: `LabService#createAuthorGraph_NoEagerLoads`
- In `Author` and `Book` entities, decide cascade/orphanRemoval strategies (**TODO[REL-1]** in entities).
- Replace repository calls (**TODO[CASCADE-1]**) so that **only one save** is needed to persist the whole graph.
- Force a flush (`em.flush()`) and read logs. Explain:
  - Why were N INSERTs issued?
  - In what order and why?
  - How would this differ under the `mysql` profile (IDENTITY)?

### EX-2: LazyInitializationException vs fetch-join
- File: `LabService#loadAuthorLazy` (**TODO[LAZY-1]**)
- Return an `Author` inside a read-only transaction. Outside the transaction, access `author.getBooks().size()` and observe.
- Fix it by implementing **Q-1** in `AuthorRepository` to fetch-join books. Re-run and compare SQL.
- BONUS: Implement **Q-2** to fetch author + books + chapters in one query (hint: `distinct`).

### EX-3: Dirty checking & flush boundaries
- File: `LabService#renameAuthor` (**TODO[FLUSH-1]**)
- Change the author's name. When does the `UPDATE` happen?
  - Try with explicit `em.flush()`.
  - Try issuing a count query afterwards (FlushMode.AUTO forces flush).
  - Try with/without transaction commit (comment the runner call to isolate).

### EX-4: Merge vs Persist with detached entities
- Files: `LabService#getDetachedAuthor`, `LabService#reattachWithMerge` (**TODO[MERGE-1]**)
- Load author in one method (returns **detached**). In another method, modify and **merge** it:
  - Use `em.merge(detached)` **and remember to use the returned managed instance** to set fields.
  - Explain what happens if you call `persist(detached)` by mistake.

### EX-5: Orphan removal
- File: `LabService#removeOneBook` (**TODO[ORPHAN-1]**)
- Configure `orphanRemoval=true` where appropriate (Author→Book, Book→Chapter) and set cascades.
- Remove one book from the author's collection. Observe whether Hibernate emits `DELETE` vs FK nulling.

---

## Advanced experiments

1) **Batching** (sequence only):  
   - Uncomment `hibernate.jdbc.batch_size=30` and run default profile.  
   - Insert many rows and compare SQL round-trips vs `mysql` profile.

2) **ID strategies**:  
   - Use the alternate entities:
     - `domain.altid.AuthorIdentity` (IDENTITY)
     - `domain.altseq.AuthorSequence` (SEQUENCE, allocationSize=50)
     - `domain.alttable.AuthorTable` (TABLE, allocationSize=20)
   - Create simple repositories (already provided in `repo.alt`) and persist hundreds of rows. Compare logs.

3) **N+1 detector** (manual):  
   - Write a loop that loads all authors and iterates books/chapters.  
   - Add a fetch-join query; compare the number of SQL statements.

---

## What to submit / verify

- For each TODO, add a short comment explaining *why* (under the hood) Hibernate behaved the way it did:
  - PC state changes
  - Flush triggers
  - Dirty checking & snapshots
  - Insert ordering / batching
  - Lazy proxy initialization rules
  - Merge semantics

When you’re done, share your diffs or paste the relevant parts, and we’ll review together like a real code walkthrough.
