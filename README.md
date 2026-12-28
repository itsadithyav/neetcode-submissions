# NeetCode Solutions — @itsadithyav

> Synced automatically from [NeetCode.io](https://neetcode.io) · Repository: `neetcode-submissions`

---

## What is this?

[NeetCode.io](https://neetcode.io) is a coding interview preparation platform featuring curated problems, video solutions, and an in-browser code editor. This repository is automatically populated with your accepted (or all) solutions using the **GitHub Sync** feature.

---

## How GitHub Sync works

1. **Connect your GitHub account** on [neetcode.io/profile/github](https://neetcode.io/profile/github).
2. **Auto-commit** — every time you submit a solution on NeetCode, it is pushed here automatically (configurable by status).
3. **Bulk Sync** — push all your past solutions at once from the GitHub settings page.
4. **Manual sync** — from the submission history panel on any problem page, sync or remove individual submissions.

---

## Repository structure

Solutions are organized by topic folder, then problem ID. Each submission is stored as a separate file:

```
<topic-folder>/
  <problem-id>/
    submission-0.<ext>   ← first submission
    submission-1.<ext>   ← second submission
    ...
```

**Example:**
```
Data Structures & Algorithms/two-integer-sum/submission-0.py
Data Structures & Algorithms/binary-search/submission-0.ts
Python For Beginners/python-hello-world/submission-0.py
```

---

## Supported languages

| Language | Extension |
|---|---|
| Python | `.py` |
| JavaScript | `.js` |
| TypeScript | `.ts` |
| Java | `.java` |
| C++ | `.cpp` |
| C# | `.cs` |
| Go | `.go` |
| Rust | `.rs` |
| Kotlin | `.kt` |
| Swift | `.swift` |
| SQL | `.sql` |

---

## Settings

Manage your sync preferences at [neetcode.io/profile/github](https://neetcode.io/profile/github):

- **Auto-commit toggle** — enable or disable automatic commits on submission
- **Status filter** — sync all submissions or accepted only
- **Rename repository** — rename this repo or start fresh with a new one
- **Bulk Sync** — push all past solutions at once (rate-limited)

---

## Topics & Submissions Index

### 1. Summary

| Metric | Value |
|---|---|
| **Total Scanned Submission Files** | 31 |
| **Unique Problems** | 14 |
| **Total Custom Buckets** | 8 |
| **Language Breakdown** | Java (`.java`): 31 files (100%) |

> **Deduplication note:** Each of the 14 unique problem directories under `Data Structures & Algorithms/` is assigned to one primary custom topic bucket (ordered from basic to advanced) so unique problem counts (`14`) and submission counts (`31`) sum cleanly without double-counting. Cross-cutting techniques used in individual submissions (e.g., `Hashing` in early submissions of cycle-detection problems) are noted per submission.

---

### 2. Topic Overview

| Custom Bucket | Unique Problems | Total Submissions | Primary & Cross-Cutting Tags |
|---|---:|---:|---|
| 1. Arrays & Hashing | 2 | 7 | Arrays, Hashing (`HashMap`, `HashSet`) |
| 2. Strings & Character Frequency | 1 | 1 | Strings, Frequency Array (`int[26]`), Hashing |
| 3. Two Pointers (Strings) | 1 | 4 | Two Pointers, Strings |
| 4. Sliding Window | 3 | 6 | Sliding Window, Arrays, Strings, Hashing, Two Pointers |
| 5. Stack | 1 | 1 | Stack (`ArrayDeque`), Strings |
| 6. Linked List | 3 | 3 | Linked List, Two Pointers, Fast & Slow Pointers |
| 7. Fast & Slow Pointers (Cycle Detection & Math) | 2 | 5 | Fast & Slow Pointers, Hashing (`HashSet`), Math |
| 8. Sorting & Intervals | 1 | 4 | Sorting (`Arrays.sort`), Intervals, Stack |
| **Total** | **14** | **31** | — |

---

### 3. Detailed Sections by Custom Bucket

#### Bucket 1: Arrays & Hashing

##### LC 217 | NC unverified (NC 150 & 250 — `duplicate-integer`) | Contains Duplicate
- `submission-0.java` | Time: `O(n)` avg | Space: `O(n)` | Uses `HashMap<Integer, Integer>` (`hussMap`) checking `get(num) != null` with `if/else` insert; boxed `Integer` objects add Java heap overhead vs. primitive structures. | `Data Structures & Algorithms/duplicate-integer/submission-0.java`
- `submission-1.java` | Time: `O(n)` avg | Space: `O(n)` | Same `HashMap<Integer, Integer>` approach; removes redundant `else` keyword before `hussMap.put(num, 1)`. | `Data Structures & Algorithms/duplicate-integer/submission-1.java`
- `submission-2.java` | Time: `O(n)` avg | Space: `O(n)` | Switches from `HashMap` to `Set<Integer>` (`HashSet`) and uses `if (!set.add(num)) return true;` (still backed by `HashMap<Integer, Object>` internally in Java). | `Data Structures & Algorithms/duplicate-integer/submission-2.java`
- `submission-3.java` | Time: `O(n)` avg | Space: `O(n)` | Identical to `submission-2.java` (`HashSet` with `!set.add(num)`). | `Data Structures & Algorithms/duplicate-integer/submission-3.java`

##### LC 1 | NC unverified (NC 150 & 250 — `two-integer-sum`) | Two Sum
- `submission-0.java` | Time: `O(n)` avg | Space: `O(n)` | Single-pass `HashMap<Integer, Integer>` storing value -> index and checking `target - nums[i]` complement; boxed `Integer` entries in Java. | `Data Structures & Algorithms/two-integer-sum/submission-0.java`
- `submission-1.java` | Time: `O(n)` avg | Space: `O(n)` | Identical to `submission-0.java`. | `Data Structures & Algorithms/two-integer-sum/submission-1.java`
- `submission-2.java` | Time: `O(n)` avg | Space: `O(n)` | Identical to `submission-0.java`. | `Data Structures & Algorithms/two-integer-sum/submission-2.java`

---

#### Bucket 2: Strings & Character Frequency

##### LC 242 | NC unverified (NC 150 & 250 — `is-anagram`) | Valid Anagram
- `submission-0.java` | Time: `O(n)` | Space: `O(1)` | Early length-mismatch exit, then single pass updating a fixed `int[26]` balance array (`s.charAt(i) - 'a'` incremented, `t.charAt(i) - 'a'` decremented) followed by zero-check. Space is `O(1)` due to fixed alphabet size; assumes lowercase ASCII `'a'..'z'` only. | `Data Structures & Algorithms/is-anagram/submission-0.java`

---

#### Bucket 3: Two Pointers (Strings)

##### LC 125 | NC unverified (NC 150 & 250 — `is-palindrome`) | Valid Palindrome
- `submission-0.java` | Time: `O(n)` | Space: `O(1)` | Converging two pointers (`bottom`, `top`) directly over `String s` using `Character.isLetterOrDigit` and `Character.toLowerCase`; avoids allocating a filtered `String`/`char[]`. | `Data Structures & Algorithms/is-palindrome/submission-0.java`
- `submission-1.java` | Time: `O(n)` | Space: `O(1)` | Same single-branch pointer advance per loop iteration as `submission-0.java`, renaming pointers to `start` and `end`. | `Data Structures & Algorithms/is-palindrome/submission-1.java`
- `submission-2.java` | Time: `O(n)` | Space: `O(1)` | Refactors skipping into inner `while` loops and replaces `Character.isLetterOrDigit` with a custom ASCII-range `isLetterOrDigit(char)` helper (`'A'..'Z'`, `'a'..'z'`, `'0'..'9'`). | `Data Structures & Algorithms/is-palindrome/submission-2.java`
- `submission-3.java` | Time: `O(n)` | Space: `O(1)` | Identical to `submission-2.java`. | `Data Structures & Algorithms/is-palindrome/submission-3.java`

---

#### Bucket 4: Sliding Window

##### LC 121 | NC unverified (NC 150 & 250 — `buy-and-sell-crypto`) | Best Time to Buy and Sell Stock
- `submission-1.java` | Time: `O(n)` | Space: `O(1)` | Two pointers / sliding window (`left = 0, right = 1`) with 3 explicit branches (`< 0` resets `left = right`, `> profit` updates `profit`, else advances `right`). Note: `submission-0` is absent. | `Data Structures & Algorithms/buy-and-sell-crypto/submission-1.java`
- `submission-4.java` | Time: `O(n)` | Space: `O(1)` | Simplified 2-branch loop (`prices[right] > prices[left]` updates `maxProfit = Math.max(...)`, else `left = right`; `right++` factored out). Note: `submission-2, 3` are absent. | `Data Structures & Algorithms/buy-and-sell-crypto/submission-4.java`
- `submission-6.java` | Time: `O(n)` | Space: `O(1)` | Identical algorithm to `submission-4.java` with shortened variable names (`mP`, `l`, `r`). Note: `submission-5` is absent. | `Data Structures & Algorithms/buy-and-sell-crypto/submission-6.java`

##### LC 219 | NC unverified (NC 250 only; not in NC 150 — `contains-duplicate-ii`) | Contains Duplicate II
- `submission-0.java` | Time: `O(n)` avg | Space: `O(min(n, k + 1))` | Fixed-width sliding window (`Left`, `i - Left > k` evicts `nums[Left]`) backed by `HashSet<Integer>`; performs separate `set.contains(...)` then `set.add(...)` calls (boxed `Integer` overhead in Java). | `Data Structures & Algorithms/contains-duplicate-ii/submission-0.java`
- `submission-1.java` | Time: `O(n)` avg | Space: `O(min(n, k + 1))` | Combines lookup and insertion into `if (!set.add(nums[i])) return true;` while keeping the same window eviction logic. | `Data Structures & Algorithms/contains-duplicate-ii/submission-1.java`

##### LC 3 | NC unverified (NC 150 & 250 — `longest-substring-without-duplicates`) | Longest Substring Without Repeating Characters
- `submission-0.java` | Time: `O(n)` avg | Space: `O(min(n, m))` | Variable-size sliding window (`l`, `r`) with `HashMap<Character, Integer>` storing each character's latest index; jumps `l = Math.max(l, map.get(a) + 1)` to avoid moving `l` backward. `m` is charset size (up to `2^16` UTF-16 `char` values in Java, with boxed `Character`/`Integer` entries). | `Data Structures & Algorithms/longest-substring-without-duplicates/submission-0.java`

---

#### Bucket 5: Stack

##### LC 20 | NC unverified (NC 150 & 250 — `validate-parentheses`) | Valid Parentheses
- `submission-0.java` | Time: `O(n)` | Space: `O(n)` | Odd-length fast-fail, then uses `Deque<Character>` (`ArrayDeque`, avoiding legacy `Stack` synchronization) pushing the *expected closing* bracket (`')'`, `'}'`, `']'`) for each opener and popping/comparing on closers; boxed `Character` elements in Java. | `Data Structures & Algorithms/validate-parentheses/submission-0.java`

---

#### Bucket 6: Linked List

##### LC 206 | NC unverified (NC 150 & 250 — `reverse-a-linked-list`) | Reverse Linked List
- `submission-0.java` | Time: `O(n)` | Space: `O(1)` | Iterative in-place pointer reversal (`prev`, `curr`, `next`), avoiding `O(n)` JVM call-stack frames from recursion. | `Data Structures & Algorithms/reverse-a-linked-list/submission-0.java`

##### LC 21 | NC unverified (NC 150 & 250 — `merge-two-sorted-linked-lists`) | Merge Two Sorted Lists
- `submission-0.java` | Time: `O(min(n, m))` (worst-case `O(n + m)`) | Space: `O(1)` | Iterative two-pointer merge using a single sentinel dummy node (`new ListNode(0)`) and `O(1)` tail splice once either list is exhausted. | `Data Structures & Algorithms/merge-two-sorted-linked-lists/submission-0.java`

##### LC 141 | NC unverified (NC 150 & 250 — `linked-list-cycle-detection`) | Linked List Cycle
- `submission-0.java` | Time: `O(n)` | Space: `O(1)` | Floyd's Tortoise and Hare (`slow` moves 1 step, `fast` moves 2 steps) checking `slow == fast` reference equality. | `Data Structures & Algorithms/linked-list-cycle-detection/submission-0.java`

---

#### Bucket 7: Fast & Slow Pointers (Cycle Detection & Math)

##### LC 287 | NC unverified (NC 150 & 250 — `find-duplicate-integer`) | Find the Duplicate Number
- `submission-0.java` | Time: `O(n)` avg | Space: `O(n)` | Uses `HashSet<Integer>` (`!set.add(i)`) to detect the duplicate; straightforward hashing approach, though it uses `O(n)` extra space rather than the `O(1)` extra-space constraint. | `Data Structures & Algorithms/find-duplicate-integer/submission-0.java`
- `submission-1.java` | Time: `O(n)` | Space: `O(1)` | Transitions to Floyd's Cycle Detection (`slow`, `fast`, `tooslow`) treating array values as next-index pointers: Phase 1 finds intersection, Phase 2 resets `tooslow = 0` to locate cycle entrance. | `Data Structures & Algorithms/find-duplicate-integer/submission-1.java`
- `submission-2.java` | Time: `O(n)` | Space: `O(1)` | Same Floyd's Cycle Detection as `submission-1.java`, returning `tooslow` directly inside the Phase 2 `while (true)` loop instead of `break` + trailing `return`. | `Data Structures & Algorithms/find-duplicate-integer/submission-2.java`

##### LC 202 | NC unverified (NC 150 & 250 — `non-cyclical-number`) | Happy Number
- `submission-0.java` | Time: `O(log n)` | Space: `O(log n)` (bounded `O(1)` for 32-bit `int`) | Extracts and squares digits via `digitExtractionAndSquaring`, tracking visited sums in a `HashSet<Integer>` to detect non-`1` cycles. After 1 step, 32-bit `int` values drop to `<= 810` (`9^2 * 10`), bounding set size to a small constant. | `Data Structures & Algorithms/non-cyclical-number/submission-0.java`
- `submission-1.java` | Time: `O(log n)` | Space: `O(1)` | Replaces `HashSet` with Floyd's Cycle Detection (`m` = 1 step, `o` = 2 steps in `do..while`), plus an `n == 1` early exit; eliminates heap allocations. | `Data Structures & Algorithms/non-cyclical-number/submission-1.java`

---

#### Bucket 8: Sorting & Intervals

##### LC 56 | NC unverified (NC 150 & 250 — `merge-intervals`) | Merge Intervals
- `submission-0.java` | Time: `O(n log n)` | Space: `O(n)` | Sorts intervals by start via `Arrays.sort(intervals, (a, b) -> a[0] - b[0])` (note: subtraction comparator risks integer overflow for extreme values), merges using `Stack<int[]>` (legacy synchronized class), and loops from `i = 0` (redundant self-check with `intervals[0]`). In Java, `Arrays.sort` on `int[][]` uses `TimSort` (`O(n)` aux space worst-case) alongside `Stack` + `toArray` output (`O(n)`). | `Data Structures & Algorithms/merge-intervals/submission-0.java`
- `submission-1.java` | Time: `O(n log n)` | Space: `O(n)` | Replaces subtraction comparator with overflow-safe `Comparator.comparingInt(a -> a[0])`; loop still starts at `i = 0`. | `Data Structures & Algorithms/merge-intervals/submission-1.java`
- `submission-2.java` | Time: `O(n log n)` | Space: `O(n)` | Fixes loop start to `i = 1`, avoiding the redundant overlap check on `intervals[0]`. | `Data Structures & Algorithms/merge-intervals/submission-2.java`
- `submission-3.java` | Time: `O(n log n)` | Space: `O(n)` | Identical to `submission-2.java`. | `Data Structures & Algorithms/merge-intervals/submission-3.java`

---

### 4. Unmapped / Ambiguous

- **NeetCode Q.no (`NC <num>`) across all 14 problems (`31` files):** `neetcode.io` identifies problems by URL slug and topic category rather than an official global `1..150` or `1..250` numeric Q.no, and community spreadsheets/trackers assign different sequential numbers. Accordingly, `NC <num>` is marked `unverified` everywhere rather than guessing numbers. All 14 problems are mapped to verified LeetCode problem numbers (`LC <num>`) and verified NeetCode list membership:
  - **NeetCode 150 & NeetCode 250 (13 problems):** `buy-and-sell-crypto` (LC 121), `duplicate-integer` (LC 217), `find-duplicate-integer` (LC 287), `is-anagram` (LC 242), `is-palindrome` (LC 125), `linked-list-cycle-detection` (LC 141), `longest-substring-without-duplicates` (LC 3), `merge-intervals` (LC 56), `merge-two-sorted-linked-lists` (LC 21), `non-cyclical-number` (LC 202), `reverse-a-linked-list` (LC 206), `two-integer-sum` (LC 1), `validate-parentheses` (LC 20).
  - **NeetCode 250 only, not in NeetCode 150 (1 problem):** `contains-duplicate-ii` (LC 219).
- **Missing submission indices:** `buy-and-sell-crypto/` has gaps (`submission-0`, `2`, `3`, `5` absent; only `1, 4, 6` exist).
- **Ambiguous problem slug mappings:** None — all 14 folder slugs under `Data Structures & Algorithms/` map unambiguously to both NeetCode problem pages and LeetCode problems.

---

*Generated by [NeetCode GitHub Integration](https://neetcode.io)*
