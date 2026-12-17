# Limits: what "approaches" really means

Some questions can't be answered by plugging in a number. What is the slope of a curve at a single point?
What do you get from infinitely many rectangles? Putting the numbers straight in gives nonsense such as
$\frac{0}{0}$ or $\infty \cdot 0$.

A limit gets round this by asking a different question. Not "what is the value **at** this point?" but
"what value do we close in on as we get **near** it?"

$$\lim_{x \to a} f(x) = L$$

Read it as "as $x$ gets close to $a$, $f(x)$ gets close to $L$".

## 1. A function with a hole

Take this function, and try $x = 1$:

$$f(x) = \frac{x^2 - 1}{x - 1}, \qquad f(1) = \frac{0}{0}$$

There is no value at $x = 1$. But look at what happens close to it, from both sides:

| distance from 1 | from the left | from the right |
|---:|---:|---:|
| 0.5 | f(0.5) = 1.5 | f(1.5) = 2.5 |
| 0.1 | f(0.9) = 1.9 | f(1.1) = 2.1 |
| 0.01 | f(0.99) = 1.99 | f(1.01) = 2.01 |
| 0.001 | f(0.999) = 1.999 | f(1.001) = 2.001 |

Both sides head for $2$. Algebra shows why: $x^2 - 1 = (x-1)(x+1)$, so for every $x$ **except** $1$,

$$\frac{x^2 - 1}{x - 1} = \frac{(x-1)(x+1)}{x-1} = x + 1$$

The graph is the straight line $x + 1$ with one point missing.

![Left: the line x + 1 with a hole at x = 1, height 2. Right: a band around 2 on the y-axis and the matching band around 1 on the x-axis.](images/limits/hole.svg)

So $\lim_{x \to 1} f(x) = 2$, even though $f(1)$ doesn't exist. **A limit never looks at the point itself,
only at its neighbours.** That is why cancelling $(x - 1)$ is allowed: $x$ is never actually $1$, so we never
divide by zero.

## 2. The precise meaning: a challenge and a reply

"Gets close to" is vague. How close? The precise version is a game:

1. You name a tolerance $\varepsilon$ (epsilon), as small as you like: "keep $f(x)$ within $\varepsilon$ of $L$".
2. I reply with a distance $\delta$ (delta): "then stay within $\delta$ of $a$".
3. If I can always reply, however small your $\varepsilon$ is, the limit is $L$.

On the right of the figure, the green band is your challenge and the blue band is my reply. Inside the blue
band, the curve never leaves the green one. In symbols:

$$\text{for every } \varepsilon > 0 \text{ there is a } \delta > 0 \text{ such that } \quad 0 < |x - a| < \delta \;\Rightarrow\; |f(x) - L| < \varepsilon$$

The $0 < |x - a|$ part says $x \neq a$: the point itself is left out.

**For our example** the reply is easy. Away from $x = 1$,

$$|f(x) - 2| = |(x + 1) - 2| = |x - 1|$$

so $\delta = \varepsilon$ always works. Want to be within $0.001$ of $2$? Stay within $0.001$ of $1$.

Nothing here moves or is "infinitely small". Every number in the definition is an ordinary positive number.

## 3. When there is no limit

![Three graphs: a jump, 1/x² shooting upwards, and sin(1/x) oscillating faster and faster.](images/limits/failures.svg)

- **Jump:** the left side heads for one number and the right side for another. Each one-sided limit exists,
  written $\lim_{x \to 0^-}$ and $\lim_{x \to 0^+}$, but they disagree, so there is no limit.
- **Blow-up:** $1/x^2$ grows past every number. We write $\lim_{x \to 0} 1/x^2 = \infty$, but that describes
  *how* it fails to settle. $\infty$ is not a number it reaches.
- **Wobble:** $\sin(1/x)$ keeps swinging between $-1$ and $1$, faster and faster, and never settles.

## 4. Limits at infinity

We can also ask what happens as $n$ grows without end:

$$\lim_{n \to \infty} \frac{1}{n} = 0$$

$1/n$ is never $0$, but it gets as close as you like and stays there. The game is the same, except that the
reply is "go past this $N$" instead of "stay within this $\delta$". For a tolerance of $0.001$, reply $N = 1000$.

For fractions, divide top and bottom by the biggest power and let the small parts vanish:

$$\lim_{n \to \infty} \frac{3n^2 + 5n}{2n^2 + 1} = \lim_{n \to \infty} \frac{3 + 5/n}{2 + 1/n^2} = \frac{3}{2}$$

**This settles $0.999\ldots = 1$.** The dots *mean* a limit: the number that $0.9, 0.99, 0.999, \ldots$
approaches. The gap after $n$ nines is $1/10^n$, which goes to $0$. So $0.999\ldots$ isn't "just below" $1$. It
is another way to write $1$.

## 5. Working limits out

Limits respect ordinary arithmetic. If both limits exist, then the limit of a sum is the sum of the limits,
and the same goes for differences, products and quotients (as long as the bottom limit isn't $0$).

So, in order:

1. **Plug in.** If $f$ is continuous at $a$, the limit is just $f(a)$. In fact that is the definition of
   *continuous*: $\lim_{x \to a} f(x) = f(a)$, with no holes, jumps or surprises.
2. **Got $\frac{0}{0}$? Simplify.** Factor and cancel, as in section 1.
3. **Still stuck? Squeeze it** between two functions you do know.

$\frac{0}{0}$ is called *indeterminate* because it doesn't tell you the answer. All of these give
$\frac{0}{0}$ at $x = 0$, with three different results:

$$\frac{2x}{x} \to 2 \qquad\quad \frac{x^2}{x} \to 0 \qquad\quad \frac{x}{x^3} \to \infty$$

## 6. Going further: the squeeze, and sin x / x

This limit can't be done by cancelling, and the derivative of $\sin x$ depends on it:

$$\lim_{x \to 0} \frac{\sin x}{x} = 1 \qquad (x \text{ in radians})$$

| x | sin x / x |
|---:|---:|
| 0.5 | 0.958851 |
| 0.1 | 0.998334 |
| 0.01 | 0.999983 |

Comparing areas inside a unit circle (a triangle inside a sector inside a bigger triangle) gives, for small
$x \neq 0$:

$$\cos x < \frac{\sin x}{x} < 1$$

![sin x / x trapped between cos x below and 1 above, all meeting at height 1 when x = 0.](images/limits/squeeze.svg)

The floor rises to $\cos 0 = 1$ and the ceiling is already $1$. The function in between has nowhere else to
go. This is the **squeeze theorem**. The same argument closes the gap between left and right rectangles in
[integrals.md](integrals.md).

**L'Hôpital's rule** is a shortcut for $\frac{0}{0}$ and $\frac{\infty}{\infty}$ once you know derivatives. If
the limit on the right exists, then

$$\lim_{x \to a} \frac{f(x)}{g(x)} = \lim_{x \to a} \frac{f'(x)}{g'(x)}$$

Near the point, both functions look like straight lines through $0$, so only their slopes matter. Don't use it
to *prove* that $\frac{\sin x}{x} \to 1$, though: finding the derivative of $\sin x$ already uses that limit.

## 7. Where limits are used

Almost the whole engine of calculus, and a surprising amount of everyday maths, is built out of limits. Any time
maths needs to bridge the gap between the **finite** (which we can compute) and the **infinite** or **infinitely
small** (which we can't), a limit is doing the work.

| idea | the limit behind it |
|---|---|
| derivative | $\displaystyle\lim_{h \to 0} \frac{f(x+h) - f(x)}{h}$ |
| integral | $\displaystyle\lim_{n \to \infty} \sum_{i=1}^{n} f(x_i)\,\Delta x$ |
| improper integral | $\displaystyle\lim_{b \to \infty} \int_a^b f(x)\,dx$ |
| infinite series | $\displaystyle\lim_{N \to \infty} \sum_{k=0}^{N} a_k$ |
| continuity at $a$ | $\displaystyle\lim_{x \to a} f(x) = f(a)$ |
| the number $e$ | $\displaystyle\lim_{n \to \infty} \left(1 + \frac{1}{n}\right)^n$ |
| $\pi$ (Archimedes) | $\displaystyle\lim_{n \to \infty} n \sin\frac{\pi}{n}$, half the perimeter of an $n$-sided polygon |
| $\sqrt2$, $0.999\ldots$ | the limit of $1.4, 1.41, 1.414, \ldots$ and of $0.9, 0.99, 0.999, \ldots$ |
| asymptote | $\displaystyle\lim_{x \to \infty} f(x) = L$, or $f(x) \to \pm\infty$ as $x \to a$ |
| golden ratio $\varphi$ | $\displaystyle\lim_{n \to \infty} \frac{F_{n+1}}{F_n}$ (Fibonacci) |
| terminal velocity | $\displaystyle\lim_{t \to \infty} v(t)$ |

### Derivatives: speed at a single instant

To find your speed at one frozen instant, you can't divide distance by zero time: that gives $\frac{0}{0}$.
Instead, measure the average speed over a tiny time gap $h$, and take the limit as the gap shrinks to $0$:

$$f'(x) = \lim_{h \to 0} \frac{f(x+h) - f(x)}{h}$$

See [derivatives.md](derivatives.md).

**Why a computer can't just use a tiny $h$.** On a computer, $h$ can't actually go to $0$. For $f(x) = e^x$ at
$x = 0$ (true answer $1$), using ordinary 64-bit floating point:

| $h$ | $\frac{e^h - 1}{h}$ | |
|---|---|---|
| $10^{-1}$ | 1.0517 | $h$ too big: the curve bends inside the gap |
| $10^{-5}$ | 1.000005 | |
| $10^{-7}$ | 1.00000005 | about as good as it gets |
| $10^{-9}$ | 1.00000008 | getting *worse* |
| $10^{-13}$ | 0.9992 | |
| $10^{-15}$ | 1.110 | rounding error swamps the answer |

Past about $10^{-8}$, $e^h - 1$ subtracts two numbers so close together that most of their digits cancel. The
limit is exact, but a finite machine can only approach it so far. (Real software uses better formulas, or
differentiates the code symbolically, for exactly this reason.)

### Infinite series: endless sums

Adding infinitely many numbers is *defined* as the limit of the running total. The classic one is Zeno's: walk
half-way to a wall, then half the remaining distance, then half again…

$$\frac12 + \frac14 + \frac18 + \cdots = \lim_{n \to \infty}\Bigl(1 - \frac{1}{2^n}\Bigr) = 1$$

![Animation: a bar from 0 to 1 filled by pieces of size one half, one quarter, one eighth and so on, each covering half of the gap that is left. After n terms the total is 1 - 1/2^n and the gap 1/2^n shrinks to 0.](images/limits/zeno.svg)

No finite number of steps reaches the wall, but the infinite sum is exactly $1$. Infinitely many steps can add up to
a finite distance, which resolves Zeno's paradox.

![Still version: the bar after four terms, 0.9375.](images/limits/zeno-still.svg)

Taylor series write $\sin x$, $\cos x$ and $e^x$ as endless sums like this (see [taylor-series.md](taylor-series.md)).
Calculators and maths libraries use the same idea, with a twist. They shrink the input into a small range first,
then use a short polynomial tuned to be as accurate as possible over that range (or a shift-and-add method called
CORDIC), rather than the raw Taylor series.

### Continuity: no holes, jumps or breaks

A graph is **continuous** at $a$ when where the curve is *heading* matches where it actually *lands*:

$$\lim_{x \to a} f(x) = f(a)$$

That needs three things: $f(a)$ exists, the limit exists, and they are equal. The hole in section 1 fails the first,
and a jump fails the second (see [failures.svg](images/limits/failures.svg)).

### The number $e$: continuous compounding

Put 1 in a bank at 100% interest a year. Paid once, you end the year with $2$. Paid twice (50% each half-year),
$1.5^2 = 2.25$. Paid $n$ times, $(1 + \frac1n)^n$. Paying more and more often helps less and less, and the total
closes in on a limit, **Euler's number**:

$$e = \lim_{n \to \infty} \Bigl(1 + \frac1n\Bigr)^n = 2.71828\ldots$$

![Animation: the balance over one year starting at 1 with 100 percent interest compounded once, twice, quarterly, monthly and daily. The staircase ends at 2, 2.25, 2.441, 2.613 and 2.715, closing in on the smooth curve e^t and the final value e.](images/limits/compound.svg)

| compounding | $n$ | $(1 + \frac1n)^n$ |
|---|---|---|
| yearly | 1 | 2 |
| half-yearly | 2 | 2.25 |
| quarterly | 4 | 2.44141 |
| monthly | 12 | 2.61304 |
| daily | 365 | 2.71457 |
| continuously | $\to \infty$ | $\to e = 2.71828$ |

![Still version: monthly compounding, 2.61304.](images/limits/compound-still.svg)

$e$ then powers compound interest, population growth and radioactive decay. See
[exponential-and-log.md](exponential-and-log.md).

### $\pi$: Archimedes' polygons

Around 250 BC, Archimedes trapped $\pi$ between two polygons: one inside a circle of radius $1$ and one outside.
Half the perimeter of each is a number you can compute, and the circle's half-perimeter, $\pi$, lies in between.
Doubling the sides squeezes the gap:

![Animation: a circle of radius 1 with regular polygons of 6, 12, 24, 48 and 96 sides inside it (blue) and outside it (red). Half the perimeters trap pi, from 3 and 3.464 for 6 sides to 3.14103 and 3.14271 for 96 sides.](images/limits/polygon-pi.svg)

| sides | inside: $n\sin\frac{\pi}{n}$ | outside: $n\tan\frac{\pi}{n}$ |
|---|---|---|
| 6 | 3.00000 | 3.46410 |
| 12 | 3.10583 | 3.21539 |
| 24 | 3.13263 | 3.15966 |
| 48 | 3.13935 | 3.14609 |
| 96 | 3.14103 | 3.14271 |
| $\to \infty$ | $\to \pi$ | $\to \pi$ |

Archimedes stopped at 96 sides and proved $\frac{223}{71} < \pi < \frac{22}{7}$. It is the squeeze from section 6,
2 200 years early.

![Still version: 12 sides, 3.10583 < pi < 3.21539.](images/limits/polygon-pi-still.svg)

### Irrational numbers: $\sqrt2$ and $0.999\ldots$

You can never write down all the digits of $\sqrt2$. One way to pin it down exactly is as the limit of finite
decimals closing in on one point of the number line: $1.4, 1.41, 1.414, 1.4142, \ldots$ (Defining the real numbers
so that such limits always exist is what makes the number line have no gaps.) And as section 4 showed,
$0.999\ldots = 1$ is a limit too.

Computers find $\sqrt2$ with another limit, **Newton's method**: guess $x$, then replace it with the average of $x$
and $2/x$. If $x$ is too big, $2/x$ is too small, so the average lands in between:

| step | $x$ |
|---|---|
| 0 | 1 |
| 1 | 1.5 |
| 2 | 1.41666… |
| 3 | 1.41421568… |
| 4 | 1.41421356237469… |
| 5 | 1.41421356237310 (full machine precision) |

The number of correct digits roughly doubles each step, which is why square roots are fast.

### Asymptotes

An asymptote is a line a curve approaches far out, defined by a limit: $\lim_{x \to \infty} f(x) = L$ gives a
horizontal one, and $f(x) \to \pm\infty$ as $x \to a$ gives a vertical one. $y = \frac1x$ has both: $y = 0$ and
$x = 0$.

"Hugs it forever without touching" is common, but **not required**. $\frac{\sin x}{x}$ approaches $0$ as
$x \to \infty$, yet crosses its asymptote at every multiple of $\pi$. Only the long-run approach matters.

![Left: y = 1/x approaching the asymptote y = 0 without touching it. Right: sin x / x, with a hole at x = 0 where the limit is 1, crossing its asymptote y = 0 at every multiple of pi while still approaching 0.](images/limits/asymptotes.svg)

### More examples

**The golden ratio from Fibonacci.** In $1, 1, 2, 3, 5, 8, 13, \ldots$ each number is the sum of the two before.
The ratio of neighbours settles down:

$$\frac{2}{1} = 2,\quad \frac{8}{5} = 1.6,\quad \frac{89}{55} = 1.61818\ldots,\quad \ldots \;\longrightarrow\; \varphi = \frac{1 + \sqrt5}{2} = 1.6180339\ldots$$

**A shape with infinite edge and finite area.** Start with a triangle and add a bump to the middle third of every
edge, over and over. Each step multiplies the perimeter by $\frac43$, so it grows without limit. The added area
shrinks fast enough to settle at $\frac85$ of the triangle:

![Animation: the Koch snowflake built from a triangle; each step adds a bump to every edge. The perimeter 3 times (4/3)^n grows without limit while the area approaches 8/5 of the original triangle.](images/limits/koch.svg)

| step | edges | perimeter | area (× the triangle) |
|---|---|---|---|
| 0 | 3 | 3 | 1 |
| 1 | 12 | 4 | 1.3333 |
| 2 | 48 | 5.333 | 1.4815 |
| 3 | 192 | 7.111 | 1.5473 |
| 4 | 768 | 9.481 | 1.5766 |
| $\to \infty$ | $\to \infty$ | $\to \infty$ | $\to 1.6$ |

![Still version: the snowflake after two steps.](images/limits/koch-still.svg)

**Terminal velocity.** A skydiver speeds up until air resistance balances gravity. A standard model is
$v(t) = v_T \tanh\bigl(\frac{gt}{v_T}\bigr)$, and as $t \to \infty$ it approaches the **terminal velocity** $v_T$, about
55 m/s (200 km/h) belly-down:

| $t$ (s) | 1 | 3 | 5 | 10 | 20 | $\to \infty$ |
|---|---|---|---|---|---|---|
| $v$ (m/s) | 9.7 | 26.9 | 39.2 | 52.0 | 54.9 | $\to 55$ |

A charging capacitor, $V(t) = V_0(1 - e^{-t/RC})$, and a cooling cup of coffee approaching room temperature
follow the same pattern: a limit as $t \to \infty$ that is approached but, in the model, never reached.

**Comparing algorithms.** Which grows faster, $n \log n$ or $n^2$? Take the limit of their ratio:

$$\lim_{n \to \infty} \frac{n \log n}{n^2} = \lim_{n \to \infty} \frac{\log n}{n} = 0$$

so $n^2$ wins, and for large inputs a quadratic algorithm loses to an $n \log n$ one. A ratio tending to a
positive constant, like $\frac{3n^2 + 5n}{n^2} \to 3$, means "the same order of growth". This is what big-O
notation is built on.

**Probability as a long-run frequency.** Flip a fair coin $n$ times and track the fraction of heads. In one
simulation: $0.6$ after 10 flips, $0.47$ after 100, $0.473$ after 1 000, $0.5023$ after 10 000 and $0.49956$ after a
million. The **law of large numbers** says this fraction tends to $\frac12$. It is a limit of a special kind: random
runs can wander, but the chance of staying far from $\frac12$ shrinks to $0$.

## Summary

| Question | Answer |
|---|---|
| What is a limit? | the value a function closes in on, not its value at the point |
| When does it exist? | both sides close in on the same finite number |
| What does $\frac{0}{0}$ mean? | "not finished yet": simplify or squeeze |
| What does $\lim = \infty$ mean? | it grows past every number, so there is no finite limit |

Next: [derivatives.md](derivatives.md)
