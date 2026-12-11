# e and the natural logarithm

Two questions with one answer:

- Which function grows at a rate exactly equal to its own size? $\; e^x$
- What is the area under $\frac{1}{x}$? $\; \ln x$

They are the same fact seen from two directions, because $e^x$ and $\ln x$ undo each other.

## 1. Where e comes from

Put 1 unit of money in a bank paying 100% a year. Paid once, at the end, you get $2$. Paid in two halves of 50%,
the second half earns interest on the first, so you get $1.5 \times 1.5 = 2.25$. Split the year into $n$ parts:

$$\left(1 + \frac{1}{n}\right)^n$$

| paid | n | after 1 year |
|---|---:|---:|
| yearly | 1 | 2.000000 |
| twice a year | 2 | 2.250000 |
| monthly | 12 | 2.613035 |
| daily | 365 | 2.714567 |
| — | 10 000 | 2.718146 |
| — | 1 000 000 | 2.718280 |

More often is better, but it doesn't run away. It closes in on one number:

$$e = \lim_{n \to \infty}\left(1 + \frac{1}{n}\right)^n = 2.718281828\ldots$$

So $e$ is what **100% growth, applied continuously for one unit of time,** turns $1$ into. With rate $r$ for
time $t$, it turns $1$ into $e^{rt}$.

## 2. Why eˣ is its own derivative

Take any base $b$ and work out the slope of $b^x$ from the definition in [derivatives.md](derivatives.md):

$$\frac{b^{x+h} - b^x}{h} = b^x \cdot \frac{b^h - 1}{h}$$

The $b^x$ comes out in front. What remains doesn't depend on $x$, so it settles to a constant, $k_b$:

$$(b^x)' = k_b \cdot b^x, \qquad k_b = \lim_{h \to 0}\frac{b^h - 1}{h}$$

So **every** exponential grows in proportion to its own size. Only the constant differs:

| h | base 2 | base e | base 3 |
|---:|---:|---:|---:|
| 0.1 | 0.71773 | 1.05171 | 1.16123 |
| 0.01 | 0.69556 | 1.00502 | 1.10467 |
| 0.001 | 0.69339 | 1.00050 | 1.09922 |
| limit $k_b$ | **0.69315** | **1** | **1.09861** |

Base $2$ gives a constant below $1$ and base $3$ gives one above it. Somewhere between is a base where it is
exactly $1$, and that base is $e$:

$$(e^x)' = e^x$$

Here is why it has to be $e$. For tiny $h$, we want $\frac{b^h - 1}{h} \approx 1$, so $b^h \approx 1 + h$, so
$b \approx (1 + h)^{1/h}$. With $h = 1/n$, that is the bank formula from section 1.

![eˣ with tangents at 0, 1 and 1.6. The slope equals the height each time, so every tangent meets the axis exactly 1 unit to the left.](images/exponential-and-log/tangents.svg)

At height $2.72$ the slope is $2.72$, and at height $4.95$ it is $4.95$. Slope = height means rise ÷ run = rise,
so the run is always $1$: each tangent lands on the axis exactly one unit back.

## 3. The gap that ln x fills

The power rule for integrals is $\int x^n\,dx = \frac{x^{n+1}}{n+1}$. It works for every power except one. At
$n = -1$ it divides by zero:

$$\int \frac{1}{x}\,dx = \frac{x^0}{0} \;?$$

But $\frac{1}{x}$ is a perfectly good curve, and there is clearly area under it. So give that area a name:

$$\ln x = \int_1^x \frac{1}{t}\,dt$$

By the fundamental theorem, its derivative is automatically $\frac{1}{x}$. For $x < 1$ we go backwards, so the
area counts as negative: $\ln 1 = 0$ and $\ln 0.5 = -0.693$.

## 4. Why this area behaves like a logarithm

The defining property of a logarithm is that it turns multiplication into addition. Does this area do that?

![Left: the area under 1/t from 1 to 2 equals the area from 3 to 6. Right: eˣ and ln x are mirror images.](images/exponential-and-log/log-area.svg)

Compare the area from $1$ to $2$ with the area from $3$ to $6$. The second is **3 times as wide**, and because
$1/t$ shrinks in proportion, **3 times as low**. The two changes cancel, so both areas are $0.693$. Only the
*ratio* of the endpoints matters.

Now split the area from $1$ to $ab$ at the point $a$:

$$\ln(ab) = \underbrace{\int_1^a \frac{dt}{t}}_{\ln a} + \underbrace{\int_a^{ab} \frac{dt}{t}}_{\text{ratio } b \text{, so } \ln b} = \ln a + \ln b$$

So the area really is a logarithm.

## 5. They are the same fact

Its base is $e$, so $\ln x$ answers "what power of $e$ gives $x$?" The two functions undo each other:

$$\ln(e^x) = x, \qquad e^{\ln x} = x$$

On a graph, undoing means swapping $x$ and $y$, which is a reflection in the line $y = x$. A reflection turns
rise ÷ run into run ÷ rise, so slopes become their reciprocals:

- On $e^x$, at height $y$, the slope is $y$.
- On $\ln x$, at the mirrored point, the input is now $y$ and the slope is $\frac{1}{y}$.

That gives $(\ln x)' = \frac{1}{x}$ again, this time from $e^x$ instead of from areas.

The constants in section 2 are explained too. Any base is $e$ in disguise, $b = e^{\ln b}$, so
$b^x = e^{x \ln b}$, and the chain rule gives

$$(b^x)' = \ln b \cdot b^x$$

$k_2 = 0.69315$ is just $\ln 2$, and $k_3 = 1.09861$ is $\ln 3$.

## 6. Growth and decay

Whenever something changes **in proportion to how much of it there is**, $e$ appears:

$$\frac{dy}{dt} = k\,y \quad\Longrightarrow\quad y(t) = y_0\,e^{kt}$$

| Situation | Sign of $k$ |
|---|:---:|
| bacteria with plenty of food, continuous interest | $+$ |
| radioactive decay, a drug leaving the blood | $-$ |
| a capacitor discharging | $-$ |

**Doubling time.** Solve $e^{kt} = 2$: $\; t = \frac{\ln 2}{k} \approx \frac{0.693}{k}$. It doesn't depend on how
much you start with. For decay, the same formula gives the half-life.

**The rule of 72.** Money growing at $r\%$ a year doubles in about $72/r$ years:

| yearly growth | rule of 72 | exact |
|---:|---:|---:|
| 2% | 36 | 35.0 |
| 6% | 12 | 11.9 |
| 8% | 9 | 9.01 |
| 12% | 6 | 6.12 |

It comes from $\ln 2 = 0.693$. The $69.3$ is nudged up to $72$ because interest is paid yearly, not
continuously, and because $72$ divides nicely.

## 7. Going further

**e beats every power.** For any $n$, however large, $\lim_{x \to \infty} \frac{x^n}{e^x} = 0$. Even $x^{100}$
loses in the end. And $\ln x$ is slower than every positive power, even $x^{0.01}$. So: logs ≪ powers ≪
exponentials.

**Adding instead of multiplying.** A product of thousands of small probabilities becomes too small for a
computer to store. Their logs can simply be added, which is why statistics and machine learning work with
"log-likelihoods".

**Other bases** are only a change of scale: $\log_b x = \frac{\ln x}{\ln b}$. Computing uses base 2 to count bits:
a key chosen from $2^{128}$ equally likely values has $\log_2 2^{128} = 128$ bits of entropy.

**Imaginary powers.** Feeding $ix$ into $e^x$ gives circles instead of growth:

$$e^{ix} = \cos x + i \sin x$$

[taylor-series.md](taylor-series.md) shows why, and [fourier.md](fourier.md) puts it to use.

## Summary

| | $e^x$ | $\ln x$ |
|---|---|---|
| In words | continuous growth | area under $1/t$ from $1$ to $x$ |
| Derivative | $e^x$ | $\frac{1}{x}$ |
| Integral | $e^x + C$ | $x \ln x - x + C$ |
| Key property | $e^{a+b} = e^a e^b$ | $\ln(ab) = \ln a + \ln b$ |
| Starts from | $e^0 = 1$ | $\ln 1 = 0$ |
