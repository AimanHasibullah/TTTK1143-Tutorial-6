# Section A – Stack

1. A stack stores and retrieves data in last-in, first-out (LIFO) order.
2. `push()` adds an item; `pop()` removes and returns the top item.
3. `peek()` returns the top item without removing it.
4. Use `isEmpty()` or `empty()` for Stack.
5. `java.util.Stack`.
6. Output: 30, then 20 (on separate lines). Remaining stack: [10, 20] (bottom to top).
7. ArrayDeque is generally faster because it does not have the legacy synchronization overhead of Stack.
8. `push()`, `pop()`, `peek()`, `isEmpty()`.
9. It throws `NoSuchElementException`.
10. No. Null is prohibited so that null can indicate an empty deque when using methods such as peek.
11. Output: A. Remaining stack: [A].

## 12. Word stack trace
Stacks are shown bottom to top. A dash pops and prints the top word.

### a)

| Input | Stack | Printed |
|---|---|---|
| it | it |  |
| was | it, was |  |
| - | it | was |
| the | it, the |  |
| age | it, the, age |  |
| - | it, the | age |
| of | it, the, of |  |
| wisdom | it, the, of, wisdom |  |
| - | it, the, of | wisdom |
| - | it, the | of |
| it | it, the, it |  |
| - | it, the | it |
| was | it, the, was |  |
| - | it, the | was |
| the | it, the, the |  |
| - | it, the | the |
| - | it | the |

Output: was age wisdom of it was the the

### b)

| Input | Stack | Printed |
|---|---|---|
| if | if |  |
| you | if, you |  |
| are | if, you, are |  |
| - | if, you | are |
| - | if | you |
| determined | if, determined |  |
| to | if, determined, to |  |
| - | if, determined | to |
| - | if | determined |
| learn | if, learn |  |
| no | if, learn, no |  |
| - | if, learn | no |
| - | if | learn |
| one | if, one |  |
| - | if | one |
| can | if, can |  |
| stop | if, can, stop |  |
| you | if, can, stop, you |  |
| - | if, can, stop | you |
| - | if, can | stop |
| - | if | can |

Output: are you to determined no learn one you stop can

## 13. Decimal to binary

| n before | Remainder | Stack (bottom to top) | n after |
|---|---|---|---|
|50|0|0|25|
|25|1|0, 1|12|
|12|0|0, 1, 0|6|
|6|0|0, 1, 0, 0|3|
|3|1|0, 1, 0, 0, 1|1|
|1|1|0, 1, 0, 0, 1, 1|0|

Output: `110010`. The algorithm converts a positive decimal integer to binary by pushing remainders and popping them in reverse order.

## 14. Balanced symbols
(a) Push opening symbols. For each closing symbol, reject if the stack is empty or the popped opening symbol does not match. Ignore other characters. Accept only if the stack is empty at the end.

(b) Traces (bottom to top):

Input: `(){()[]}`

| Character | Stack | Action |
|---|---|---|
| `(` | `(` | Push |
| `)` | `empty` | Pop matching symbol |
| `{` | `{` | Push |
| `(` | `{(` | Push |
| `)` | `{` | Pop matching symbol |
| `[` | `{[` | Push |
| `]` | `{` | Pop matching symbol |
| `}` | `empty` | Pop matching symbol |

Balanced: stack is empty.

Input: `[((()){()})]`

| Character | Stack | Action |
|---|---|---|
| `[` | `[` | Push |
| `(` | `[(` | Push |
| `(` | `[((` | Push |
| `(` | `[(((` | Push |
| `)` | `[((` | Pop matching symbol |
| `)` | `[(` | Pop matching symbol |
| `{` | `[({` | Push |
| `(` | `[({(` | Push |
| `)` | `[({` | Pop matching symbol |
| `}` | `[(` | Pop matching symbol |
| `)` | `[` | Pop matching symbol |
| `]` | `empty` | Pop matching symbol |

Balanced: stack is empty.

Input: `)(`

| Character | Stack | Action |
|---|---|---|
| `)` | `empty` | Reject: empty stack |

Not balanced: Reject: empty stack.

Input: `({))`

| Character | Stack | Action |
|---|---|---|
| `(` | `(` | Push |
| `{` | `({` | Push |
| `)` | `(` | Reject: mismatch |

Not balanced: Reject: mismatch.

Input: `[[}`

| Character | Stack | Action |
|---|---|---|
| `[` | `[` | Push |
| `[` | `[[` | Push |
| `}` | `[` | Reject: mismatch |

Not balanced: Reject: mismatch.

(c) See `BalanceSymbolChecker.java`.

## 15. Expressions
(a) Infix places operators between operands (A+B), prefix before (+ A B), postfix after (A B +). Infix uses precedence and parentheses; prefix is evaluated right to left using a stack, postfix left to right.

(b) Scan prefix tokens from right to left. Push operands. For an operator, pop the first operand then the second, calculate first operator second, and push the result. The final stack item is the answer.

(c) The worksheet asks for prefix here but postfix in (d), so both are provided. To convert to prefix, use an operator stack and an expression stack. Push numbers onto the expression stack; push opening parentheses onto the operator stack. Before pushing an operator, reduce operators of greater or equal precedence (except opening parentheses). On a closing parenthesis reduce until the opening parenthesis, then discard it. A reduction pops right and left expressions and pushes `operator left right`. Reduce remaining operators at the end.

### `3 + 4 * 5`

| Token | Operator stack | Prefix expression stack |
|---|---|---|
| `3` | `empty` | `3` |
| `+` | `+` | `3` |
| `4` | `+` | `3; 4` |
| `*` | `+ *` | `3; 4` |
| `5` | `+ *` | `3; 4; 5` |
| Reduce | `+` | `3; * 4 5` |
| Reduce | `empty` | `+ 3 * 4 5` |

Prefix: `+ 3 * 4 5`. Postfix: `3 4 5 * +`. Result (Java integer arithmetic): **23**.

### `2 * 5 / 4 + 6`

| Token | Operator stack | Prefix expression stack |
|---|---|---|
| `2` | `empty` | `2` |
| `*` | `*` | `2` |
| `5` | `*` | `2; 5` |
| `/` | `/` | `* 2 5` |
| `4` | `/` | `* 2 5; 4` |
| `+` | `+` | `/ * 2 5 4` |
| `6` | `+` | `/ * 2 5 4; 6` |
| Reduce | `empty` | `+ / * 2 5 4 6` |

Prefix: `+ / * 2 5 4 6`. Postfix: `2 5 * 4 / 6 +`. Result (Java integer arithmetic): **8**.

### `2 + 3 / 4 * 6`

| Token | Operator stack | Prefix expression stack |
|---|---|---|
| `2` | `empty` | `2` |
| `+` | `+` | `2` |
| `3` | `+` | `2; 3` |
| `/` | `+ /` | `2; 3` |
| `4` | `+ /` | `2; 3; 4` |
| `*` | `+ *` | `2; / 3 4` |
| `6` | `+ *` | `2; / 3 4; 6` |
| Reduce | `+` | `2; * / 3 4 6` |
| Reduce | `empty` | `+ 2 * / 3 4 6` |

Prefix: `+ 2 * / 3 4 6`. Postfix: `2 3 4 / 6 * +`. Result (Java integer arithmetic): **2**.

### `3 * ( 4 + 5 )`

| Token | Operator stack | Prefix expression stack |
|---|---|---|
| `3` | `empty` | `3` |
| `*` | `*` | `3` |
| `(` | `* (` | `3` |
| `4` | `* (` | `3; 4` |
| `+` | `* ( +` | `3; 4` |
| `5` | `* ( +` | `3; 4; 5` |
| `)` | `*` | `3; + 4 5` |
| Reduce | `empty` | `* 3 + 4 5` |

Prefix: `* 3 + 4 5`. Postfix: `3 4 5 + *`. Result (Java integer arithmetic): **27**.

### `( 3 + 7 ) * ( 8 - 5 )`

| Token | Operator stack | Prefix expression stack |
|---|---|---|
| `(` | `(` | `` |
| `3` | `(` | `3` |
| `+` | `( +` | `3` |
| `7` | `( +` | `3; 7` |
| `)` | `empty` | `+ 3 7` |
| `*` | `*` | `+ 3 7` |
| `(` | `* (` | `+ 3 7` |
| `8` | `* (` | `+ 3 7; 8` |
| `-` | `* ( -` | `+ 3 7; 8` |
| `5` | `* ( -` | `+ 3 7; 8; 5` |
| `)` | `*` | `+ 3 7; - 8 5` |
| Reduce | `empty` | `* + 3 7 - 8 5` |

Prefix: `* + 3 7 - 8 5`. Postfix: `3 7 + 8 5 - *`. Result (Java integer arithmetic): **30**.

(d) Evaluate postfix left to right, pushing operands and replacing the top two operands with the operation result. Integer results are shown above; using real-number division instead gives 23, 8.5, 6.5, 27, 30 respectively.

## 16. Reverse string
(a) Read the string, push each character onto a stack, then pop and print until empty. Example: JAVA becomes AVAJ.
(b) See `ReversedString.java`.
