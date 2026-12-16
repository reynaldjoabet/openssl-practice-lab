# The Gaussian integral: why the bell curve's area is √π

$$\int_{-\infty}^{\infty} e^{-x^2}\,dx = \sqrt{\pi}$$

There are two surprises here. First, $e^{-x^2}$ has **no antiderivative** made of ordinary functions, yet its total
area comes out exactly. Second, the answer involves $\pi$, a number about circles, although there isn't a circle
anywhere in the question.

Both have the same explanation. In one dimension the integral is impossible; in two dimensions it's easy, and the
circle comes from there.

## 1. The problem

![The bell curve e^(−x²), with area √π ≈ 1.7725, and a rectangle of width √π and height 1 with the same area.](images/gaussian-integral/bell.svg)

The curve has height $1$ in the middle and drops off extremely fast. At $x = 3$ it's down to $0.0001$. So the
total area is finite, even though the curve never quite reaches $0$. Past $x = 1$, the curve stays below $e^{-x}$,
whose area is finite.

**Why the usual methods fail.** None of the tools in [integration-techniques.md](integration-techniques.md) apply.

- *Substitution* with $u = x^2$ needs a factor $x$ next to $e^{-x^2}$, and there isn't one.
- *By parts* just produces harder integrals.

This isn't a lack of cleverness: it has been **proved** that no formula built from powers, roots, exponentials,
logs and trig has derivative $e^{-x^2}$.

**What rectangles say.** We can still add up thin rectangles over $[-L, L]$:

| range | area | gap to √π |
|---|---:|---:|
| −1 to 1 | 1.49365 | 0.279 |
| −2 to 2 | 1.76416 | 0.0083 |
| −3 to 3 | 1.77241 | 0.000039 |
| −4 to 4 | 1.7724538236 | 0.000000027 |
| −6 to 6 | 1.7724538509 | 0 to 16 digits |

and $\sqrt{\pi} = 1.7724538509\ldots$ The question is *why*.

## 2. The trick: square it

Call the answer $I$. Instead of finding $I$, find $I^2$. Write the two copies with different letters, which changes
nothing:

$$I^2 = \left(\int_{-\infty}^{\infty} e^{-x^2}\,dx\right)\left(\int_{-\infty}^{\infty} e^{-y^2}\,dy\right) = \int_{-\infty}^{\infty}\!\!\int_{-\infty}^{\infty} e^{-x^2}\,e^{-y^2}\,dy\,dx$$

That step is the "function that splits" case from [order-of-integration.md](order-of-integration.md), run backwards:
a product of two single integrals is a double integral of the product. Now use $e^a e^b = e^{a+b}$:

$$I^2 = \iint_{\text{whole plane}} e^{-(x^2 + y^2)}\,dA$$

## 3. What we are now measuring: a round hill

![Left: the round hill z = e^(−(x² + y²)) with one ring of constant height. Right: the same ring from above, with length 2πr and width dr.](images/gaussian-integral/hill.svg)

$I^2$ is the volume under the surface $z = e^{-(x^2 + y^2)}$. And $x^2 + y^2 = r^2$ is the squared distance from the
centre, so the height depends **only on the distance**:

$$z = e^{-r^2}$$

The hill is perfectly round. This is where the circle comes from. Squaring turned a curve into a surface, and that
surface happens to be round.

## 4. Slice it into rings

Don't cut a round hill into square columns. Cut it into thin rings around the centre:

- a ring at distance $r$ with width $dr$ has length $2\pi r$, so its floor area is $2\pi r\,dr$
- the height is the same all the way round: $e^{-r^2}$
- so its volume is $e^{-r^2} \cdot 2\pi r\,dr$

That is $dA = r\,dr\,d\theta$ from [multiple-integrals.md](multiple-integrals.md), with the $\theta$ already added up to $2\pi$.
Adding all the rings:

$$I^2 = \int_0^{\infty} 2\pi r\,e^{-r^2}\,dr$$

![Ring volume 2πr e^(−r²) plotted against r, with one ring's strip marked. The total area under the curve is π.](images/gaussian-integral/rings.svg)

**And now the impossible becomes easy.** The ring's length brought in a factor $r$, which is exactly the factor that
substitution was missing in section 1. With $u = r^2$ and $du = 2r\,dr$:

$$I^2 = \pi\int_0^{\infty} e^{-u}\,du = \pi\Bigl[-e^{-u}\Bigr]_0^{\infty} = \pi(0 + 1) = \pi$$

So $I^2 = \pi$, and since $I$ is a positive area,

$$\boxed{\;\int_{-\infty}^{\infty} e^{-x^2}\,dx = \sqrt{\pi}\;}$$

Small rings are short, and far-out rings are low, so the biggest contribution comes from in between: the curve
above peaks at $r = 1/\sqrt{2} \approx 0.71$.

## 5. Is that really allowed?

Three steps above deserve a second look.

1. **Squaring into a double integral.** Fine: $e^{-x^2}$ doesn't depend on $y$, so it comes outside the inner
   integral, which is the same as the "function that splits" case.
2. **Swapping from squares to rings, over an infinite plane.** The function is never negative, so by the rule in
   [order-of-integration.md](order-of-integration.md) the order and the way of slicing can't change the answer.
3. **Infinite limits.** "Square over the whole plane" and "disc over the whole plane" both mean a limit. Here is how
   to make that airtight.

### Squeezing it

![A disc of radius R inside a square of side 2R, inside a disc of radius R√2.](images/gaussian-integral/squeeze.svg)

The function is positive, so a bigger region has more volume. The square of side $2R$ fits between a disc of radius
$R$ and a disc of radius $R\sqrt{2}$. The disc volumes come from section 4 with the rings stopping at the edge:

$$\pi\left(1 - e^{-R^2}\right) \;\le\; \left(\int_{-R}^{R} e^{-x^2}\,dx\right)^2 \;\le\; \pi\left(1 - e^{-2R^2}\right)$$

| R | inner disc | square | outer disc |
|---:|---:|---:|---:|
| 1 | 1.98587 | 2.23099 | 2.71642 |
| 2 | 3.08405 | 3.11227 | 3.14054 |
| 3 | 3.14120 | 3.14145 | 3.14159 |

As $R \to \infty$, both discs close in on $\pi$, so the square is trapped and must head there too. That's the
[squeeze theorem](limits.md) doing the work.

## 6. The family of results that follow

**Change the width.** Substitute $u = \sqrt{a}\,x$:

$$\int_{-\infty}^{\infty} e^{-a x^2}\,dx = \sqrt{\frac{\pi}{a}} \qquad (a > 0)$$

**Half of it.** The curve is symmetric, so $\int_0^{\infty} e^{-x^2}\,dx = \frac{\sqrt{\pi}}{2} \approx 0.886$.

**The normal distribution.** Substitute $x = \frac{t - \mu}{\sigma\sqrt{2}}$, so $dt = \sigma\sqrt{2}\,dx$:

$$\int_{-\infty}^{\infty} e^{-\frac{(t-\mu)^2}{2\sigma^2}}\,dt = \sigma\sqrt{2}\cdot\sqrt{\pi} = \sigma\sqrt{2\pi}$$

That is exactly why the bell curve in [probability-distributions.md](probability-distributions.md) is divided by
$\sigma\sqrt{2\pi}$: it makes the total probability $1$. Shifting by $\mu$ only slides the curve sideways and doesn't change
the area.

**Moments.** Weighting by powers of $x$ gives the variance and more. By parts, with $u = x$ and $dv = x\,e^{-x^2}dx$:

$$\int_{-\infty}^{\infty} x^2 e^{-x^2}\,dx = \Bigl[-\tfrac{x}{2}e^{-x^2}\Bigr]_{-\infty}^{\infty} + \frac{1}{2}\int_{-\infty}^{\infty} e^{-x^2}\,dx = \frac{\sqrt{\pi}}{2}$$

A neater route is to differentiate the width formula with respect to $a$. Each time, it brings down a $-x^2$:

| $\int_{-\infty}^{\infty} \ldots\,dx$ | value | how |
|---|---:|---|
| $e^{-x^2}$ | $\sqrt{\pi} \approx 1.7725$ | squaring |
| $x\,e^{-x^2}$ | $0$ | odd function: left and right cancel |
| $x^2 e^{-x^2}$ | $\frac{\sqrt{\pi}}{2} \approx 0.8862$ | $-\frac{d}{da}$ once |
| $x^4 e^{-x^2}$ | $\frac{3\sqrt{\pi}}{4} \approx 1.3293$ | $-\frac{d}{da}$ twice |

**Areas up to a point** still have no formula. They are tabulated as the *error function*,
$\operatorname{erf}(z) = \frac{2}{\sqrt{\pi}}\int_0^z e^{-t^2}\,dt$. The $\frac{2}{\sqrt{\pi}}$ in front is there so that
$\operatorname{erf}(\infty) = 1$, which is exactly the result above.

## 7. Going further

### A factorial of one half

The gamma function extends factorials to non-whole numbers: $\Gamma(n + 1) = n!$, where
$\Gamma(s) = \int_0^\infty t^{s-1}e^{-t}\,dt$. Substitute $t = x^2$ and $\Gamma\left(\frac{1}{2}\right)$ turns into our integral:

$$\Gamma\left(\tfrac{1}{2}\right) = \int_0^\infty t^{-1/2} e^{-t}\,dt = 2\int_0^\infty e^{-x^2}\,dx = \sqrt{\pi}$$

So in a sense, $\left(-\frac{1}{2}\right)! = \sqrt{\pi}$.

### The volume of a ball in any dimension

Square the integral once and you get $\pi$; multiply $n$ copies together and you get

$$\int_{\mathbb{R}^n} e^{-(x_1^2 + \cdots + x_n^2)}\,dV = \pi^{n/2}$$

Slice the same integral into thin spherical shells, as we did with rings, and it gives the surface area of every
sphere. From that comes the volume of a ball of radius $1$ in $n$ dimensions:

$$V_n = \frac{\pi^{n/2}}{\Gamma\left(\frac{n}{2} + 1\right)}$$

![Volume of the unit ball in dimensions 1 to 15. It peaks at 5.26 in dimension 5, then falls towards zero.](images/gaussian-integral/balls.svg)

Dimension 2 gives $\pi$ and dimension 3 gives $\frac{4}{3}\pi = 4.19$. Then something strange happens: the volume
peaks in dimension 5 and shrinks towards $0$. In 20 dimensions the unit ball has volume $0.026$, while the cube
around it has volume $2^{20}$, about a million. In high dimensions, almost all of a cube is in its corners. This is
why grids fail there, and why the Monte Carlo method in [multiple-integrals.md](multiple-integrals.md) is used instead.

### Why only this function works

The trick needed two properties at once:

- it **splits**: $f(x)\,f(y)$, so the square becomes a double integral
- the product is **round**: it depends only on $x^2 + y^2$, so rings work

A theorem of Herschel and Maxwell says the Gaussian $e^{-ax^2}$ is the *only* well-behaved function with both. That's
partly why it turns up in physics. Maxwell used it to find how fast gas molecules move, by assuming that the
$x$, $y$ and $z$ speeds are independent (splitting) and that no direction is special (round).

### It is its own Fourier transform

Run $e^{-x^2}$ through the [Fourier transform](fourier.md), by completing the square in the exponent and shifting:

$$\int_{-\infty}^{\infty} e^{-x^2} e^{-2\pi i \nu x}\,dx = \sqrt{\pi}\;e^{-\pi^2 \nu^2}$$

The result is another bell curve. A narrow bell in time becomes a wide one in frequency, and the other way round.
That trade-off is the uncertainty principle mentioned in the Fourier note, and the Gaussian is the case where it is
as small as it can be.

### Rectangles do unusually well

Add up rectangles of width $h$ over the whole line:

| width h | sum | error |
|---:|---:|---:|
| 1 | 1.7726372 | 0.00018 |
| 0.5 | 1.7724538509055159 | 0 to 16 digits |

Rectangles as wide as $0.5$ already give every digit a computer can store. For a curve this smooth that dies away this
fast, the errors over the whole line cancel almost perfectly (an effect explained by Fourier analysis). The
same idea is used to compute such integrals in practice.

### Where n! gets its √(2π)

Stirling's formula, $n! \approx \sqrt{2\pi n}\left(\frac{n}{e}\right)^n$, contains the same constant. Write $n!$ as the area
under $t^n e^{-t}$. That curve has one tall peak, and near the peak it is almost exactly a bell curve. Its area,
by section 6, brings in $\sqrt{2\pi}$:

| n | n! | Stirling |
|---:|---:|---:|
| 5 | 120 | 118.0 |
| 10 | 3 628 800 | 3 598 696 |

## Summary

| Step | What happens |
|---|---|
| The problem | $e^{-x^2}$ has no antiderivative, so the usual methods fail |
| Square it | $I^2$ = volume under a round hill $e^{-(x^2+y^2)}$ |
| Slice into rings | each ring adds $2\pi r\,e^{-r^2}\,dr$ |
| The key | the ring's length supplies the missing factor $r$ |
| Result | $I^2 = \pi$, so $I = \sqrt{\pi}$ |
| Consequences | the $\sigma\sqrt{2\pi}$ in the normal distribution, $\Gamma(\frac{1}{2}) = \sqrt{\pi}$, volumes of balls |
