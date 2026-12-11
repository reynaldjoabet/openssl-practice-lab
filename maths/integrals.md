# Integrals: adding up infinitely many thin rectangles

We have a curve $f(x)$ and want the area underneath it between $x = a$ and $x = b$.

There is a formula for the area of a rectangle, but none for a shape with a curved edge. So we cut the
shape into thin rectangles, add up their areas, and then make the rectangles thinner and thinner. The
integral is the number those sums close in on.

$$\int_a^b f(x)\,dx \;=\; \lim_{n\to\infty} \sum_{i=1}^{n} f(x_i)\,\Delta x$$

The rest of these notes build that line up one piece at a time, using one example throughout: the area
under $f(x) = x^2$ from $0$ to $3$. The exact answer turns out to be $9$.

## 1. One rectangle

![Left: the shaded area under x² from 0 to 3. Right: one thin rectangle of width Δx and height f(x).](images/integrals/slice.svg)

Take one thin slice of the area and treat it as a rectangle:

- its **width** is a small step along the x-axis, $\Delta x$
- its **height** is how tall the curve is there, $f(x)$
- its **area** is height × width, $f(x)\,\Delta x$

The slice isn't quite a rectangle, because the curve keeps moving across its width. But the thinner the
slice, the less the curve can change inside it, and the smaller the mistake.

## 2. Add the rectangles: big sigma

Split $[a, b]$ into $n$ strips of equal width:

$$\Delta x = \frac{b - a}{n}, \qquad x_i = a + i\,\Delta x$$

Here $x_i$ is the right-hand edge of strip number $i$. Adding all $n$ rectangles gives the estimate:

$$\text{area} \approx f(x_1)\,\Delta x + f(x_2)\,\Delta x + \dots + f(x_n)\,\Delta x = \sum_{i=1}^{n} f(x_i)\,\Delta x$$

$\Sigma$ is the Greek capital S, for **sum**. Read it as "let $i$ run from $1$ to $n$, and add up what's on
the right". This is called a **Riemann sum**.

**By hand, with 3 rectangles.** $\Delta x = (3 - 0)/3 = 1$, and the right-hand edges are $1, 2, 3$:

$$\sum_{i=1}^{3} f(x_i)\,\Delta x = 1^2\cdot 1 + 2^2\cdot 1 + 3^2\cdot 1 = 1 + 4 + 9 = 14$$

That is well above $9$, because each rectangle pokes out over the curve.

## 3. Use more rectangles

![The same area covered by 3, 6, 12 and 48 rectangles. The overshoot above the curve shrinks each time.](images/integrals/refine.svg)

The part that sticks out above the curve is the error, and it shrinks as $n$ grows.

| n | Δx | sum (right edge) | error |
|---:|---:|---:|---:|
| 3 | 1 | 14.0000 | 5.0000 |
| 6 | 0.5 | 11.3750 | 2.3750 |
| 12 | 0.25 | 10.1563 | 1.1563 |
| 48 | 0.0625 | 9.2832 | 0.2832 |
| 1000 | 0.003 | 9.0135 | 0.0135 |
| 10000 | 0.0003 | 9.0014 | 0.0014 |

No finite $n$ gives exactly $9$. But we can get as close to $9$ as we like by taking $n$ large enough.

## 4. From Σ to ∫

The integral sign is a stretched letter **S**, also for "sum". Leibniz chose it for that reason. Each part
of the finite sum has a matching part in the integral:

| Finite sum | Integral | Meaning |
|:---:|:---:|---|
| $\sum$ | $\int$ | add them all up |
| $i = 1$ to $n$ | $a$ to $b$ | where to start and stop |
| $f(x_i)$ | $f(x)$ | height of a rectangle |
| $\Delta x$ | $dx$ | width of a rectangle |
| $f(x_i)\,\Delta x$ | $f(x)\,dx$ | area of one rectangle |

So $\int_a^b f(x)\,dx$ reads as: "from $a$ to $b$, add up height × width over infinitely many, infinitely
thin rectangles".

**$\Delta x$ or $dx$?** Use $\Delta x$ for a real, measurable width such as $0.25$. Use $dx$ once the limit
has been taken. $dx$ also says which variable we are slicing along.

### What "infinitely many" really means

"Infinitely many rectangles added up" is the right picture, but nobody literally adds infinitely many
things. Taken at face value, each width would be $0$, and the total would be the meaningless
$\infty \cdot 0$.

What we do is work out the sum for $n$ rectangles, then ask which number it approaches as $n$ grows. That
number is the **limit**, and the integral is *defined* to be it. The integral is therefore exact, even
though every sum on the way to it is only an estimate.

## 5. Taking the limit by hand

For $x^2$ on $[0, 3]$ we can do this exactly. With $\Delta x = 3/n$ and $x_i = 3i/n$:

$$\sum_{i=1}^{n} \left(\frac{3i}{n}\right)^2 \frac{3}{n} = \frac{27}{n^3}\sum_{i=1}^{n} i^2$$

Now use the known formula $\sum_{i=1}^{n} i^2 = \frac{n(n+1)(2n+1)}{6}$:

$$\frac{27}{n^3}\cdot\frac{n(n+1)(2n+1)}{6} = 9 + \frac{27}{2n} + \frac{9}{2n^2}$$

Check it with $n = 3$: $9 + 4.5 + 0.5 = 14$, the same as before.

The $9$ doesn't depend on $n$. The other two terms are the error, and both go to $0$ as $n \to \infty$:

$$\int_0^3 x^2\,dx = 9$$

## 6. Where to measure the height

We used the right-hand edge of each strip, but any point in the strip is allowed.

![Six rectangles with the height taken at the left edge, the midpoint and the right edge of each strip.](images/integrals/sample-points.svg)

| n | left edge | midpoint | right edge |
|---:|---:|---:|---:|
| 6 | 6.8750 | 8.9375 | 11.3750 |
| 12 | 7.9063 | 8.9844 | 10.1563 |
| 100 | 8.8655 | 8.9998 | 9.1355 |
| 1000 | 8.9865 | 9.0000 | 9.0135 |

All three head to $9$. They get there at different speeds:

- **Left and right edges:** the error shrinks like $1/n$. Twice the rectangles, about half the error.
- **Midpoint:** the error shrinks like $1/n^2$ for smooth curves. Twice the rectangles, about a quarter of
  the error. The bit missed on one side of the midpoint nearly cancels the extra bit on the other side.

### Why they must agree

Our curve is rising, so left-edge rectangles all fit under it and right-edge rectangles all cover it. The
true area is trapped between the two sums:

$$L_n \le \text{area} \le R_n$$

Subtract one from the other, and everything cancels except the last right-hand rectangle and the first
left-hand one:

$$R_n - L_n = \bigl(f(b) - f(a)\bigr)\,\Delta x = \bigl(f(b) - f(a)\bigr)\frac{b-a}{n} \;\to\; 0$$

The gap closes, so only one number fits between them. For $n = 6$ the gap is $9 \times 0.5 = 4.5$, which
matches $11.375 - 6.875$.

## 7. Area below the axis counts as negative

Where the curve is below the x-axis, $f(x)$ is negative, so height × width is negative too. The integral
gives the **signed** area: the part above the axis minus the part below it.

![sin x from 0 to 2π, with an area of +2 above the axis and −2 below it.](images/integrals/signed-area.svg)

$$\int_0^{2\pi} \sin x\,dx = 2 + (-2) = 0$$

If you want the total area with nothing cancelling, integrate the absolute value:
$\int_0^{2\pi} |\sin x|\,dx = 4$.

## 8. The shortcut: the fundamental theorem of calculus

Working out a limit of sums every time would be painful. Luckily, integration undoes differentiation, and
the rectangles show why.

Let $A(x)$ be the area from $a$ up to $x$. Now move the right-hand edge along by a small $h$:

![The area A(x) up to x, plus one new strip of width h and height f(x).](images/integrals/ftc.svg)

The area grows by one new strip, which is nearly a rectangle of height $f(x)$ and width $h$:

$$A(x + h) - A(x) \approx f(x)\,h \quad\Longrightarrow\quad \frac{A(x+h) - A(x)}{h} \approx f(x)$$

As $h \to 0$, the left side becomes the derivative of $A$, and for a continuous $f$ the approximation
becomes exact:

$$A'(x) = f(x)$$

In words: **the area grows at a rate equal to the height of the curve.** So to find an area, find any
function $F$ whose derivative is $f$ (an *antiderivative*), and subtract its values at the two ends:

$$\int_a^b f(x)\,dx = F(b) - F(a)$$

For our example, $F(x) = \frac{x^3}{3}$, because its derivative is $x^2$:

$$\int_0^3 x^2\,dx = \frac{3^3}{3} - \frac{0^3}{3} = 9 - 0 = 9$$

That is the same $9$ as the limit in section 5, in one line.

## 9. Going further: the precise definition

The strips don't have to be equally wide. The general definition (Riemann's) goes like this:

1. Cut $[a, b]$ at any points $a = x_0 < x_1 < \dots < x_n = b$. Strip $i$ has width
   $\Delta x_i = x_i - x_{i-1}$.
2. Pick any point $x_i^*$ inside each strip to measure the height.
3. Form the sum $\sum_{i=1}^{n} f(x_i^*)\,\Delta x_i$.
4. Let the width of the **widest** strip go to $0$.

If the sums approach the same number however you cut and whichever points you pick, $f$ is **integrable**,
and that number is $\int_a^b f(x)\,dx$. It has to be the widest strip that shrinks: having more strips isn't
enough if one of them stays fat.

**When does it work?** Every continuous function on $[a, b]$ is integrable. So is a bounded function with
finitely many jumps, because the strips containing the jumps get so thin that they stop mattering.

**When does it fail?** Take the function that is $1$ at every rational number and $0$ at every irrational
one. Every strip, however thin, contains both kinds. On $[0, 1]$, choosing rational points always gives a
sum of $1$, and choosing irrational points always gives $0$. The sums never agree, so the Riemann integral
doesn't exist.

## 10. It isn't only about area

The same idea works for anything of the form "rate × small step, added up". The units multiply, just like
height × width:

| $f(x)$ | $dx$ | $\int f(x)\,dx$ |
|---|---|---|
| speed (m/s) | time (s) | distance (m) |
| power (W) | time (s) | energy (J) |
| force (N) | distance (m) | work (J) |
| probability density | range of values | probability |

Over a short time $dt$, the speed $v(t)$ barely changes, so the distance covered is about $v(t)\,dt$. Add up
all those small distances and you have the whole trip: $\int_a^b v(t)\,dt$.

## Summary

| Step | What we have | In symbols |
|---|---|---|
| 1 | one rectangle | $f(x)\,\Delta x$ |
| 2 | $n$ rectangles: an estimate | $\sum_{i=1}^{n} f(x_i)\,\Delta x$ |
| 3 | let $n \to \infty$: the exact value | $\int_a^b f(x)\,dx$ |
| 4 | the shortcut | $F(b) - F(a)$ |
