# Improper integrals: areas that stretch to infinity

An ordinary integral adds up a curve between two finite edges $a$ and $b$, under a curve that stays finite. An
**improper** integral breaks one of those rules:

- the region **stretches out forever**, like $\int_1^\infty \frac{1}{x^2}\,dx$, or
- the curve **spikes to infinity** at an edge, like $\int_0^1 \frac{1}{\sqrt x}\,dx$.

You can't chop an infinitely long region into finitely many strips, and you can't measure the height of a strip
that is infinitely tall. The fix is to do what calculus always does: **compute something finite, then take a
limit.**

## 1. A limit, in one paragraph

A **limit** is the value the output of a formula gets close to as the input approaches something (see
[limits.md](limits.md)). The input doesn't have to reach it. If $x$ approaches infinity, $x$ never settles on a
number; it just keeps growing. The limit is what happens to the **result** while $x$ does that.

Take $y = \frac{1}{x}$:

| input $x$ | output $y = 1/x$ |
|---|---|
| 10 | 0.1 |
| 100 | 0.01 |
| 1 000 | 0.001 |
| 1 000 000 | 0.000001 |
| $\to \infty$ | $\to 0$ |

The output never equals $0$, but it gets as close as you like, so the limit is $0$:
$\displaystyle\lim_{x \to \infty} \frac1x = 0$.

An ordinary integral is already a limit: the limit of the sums as the strips get thinner (see
[integrals.md](integrals.md)). An improper integral adds **one more limit** on top: the limit as an edge runs off to
infinity, or slides in towards a spike.

## 2. Infinite range: swap $\infty$ for $b$, then let $b$ run away

You can't plug $\infty$ into a formula as if it were a number. Instead, replace it with a temporary finite edge
$b$, compute the normal integral, then take the limit as $b \to \infty$:

$$\int_1^\infty \frac{1}{x^2}\,dx = \lim_{b \to \infty} \int_1^b \frac{1}{x^2}\,dx = \lim_{b \to \infty} \Bigl[-\frac1x\Bigr]_1^b = \lim_{b \to \infty} \Bigl(1 - \frac1b\Bigr) = 1$$

The region is infinitely long, yet its area is exactly $1$. If the limit exists, the integral **converges**. If it
doesn't, it **diverges**.

**Shrinking to $0$ is not enough.** Here $\frac{1}{x^2}$ is next to $\frac1x$. Both shrink to $0$ as $x$ grows, but
$\frac1x$ shrinks too slowly:

$$\int_1^\infty \frac1x\,dx = \lim_{b \to \infty} \bigl[\ln x\bigr]_1^b = \lim_{b \to \infty} \ln b = \infty$$

![Animation: two curves, 1/x squared and 1/x, shaded from 1 to a right edge b that moves to 2, 4, 8, 16, then 1000 and a million. The area under 1/x squared is 1 - 1/b and settles on 1; the area under 1/x is ln b and keeps growing.](images/improper-integrals/infinite-tail.svg)

| $b$ | $\int_1^b \frac{1}{x^2}\,dx = 1 - \frac1b$ | $\int_1^b \frac1x\,dx = \ln b$ |
|---|---|---|
| 2 | 0.5 | 0.693 |
| 16 | 0.9375 | 2.773 |
| 1 000 | 0.999 | 6.908 |
| 1 000 000 | 0.999999 | 13.82 |
| $\to \infty$ | $\to 1$ (converges) | $\to \infty$ (diverges) |

$\ln b$ grows very slowly, but it never stops growing: for any total you name, some $b$ goes past it.

![Still version: both areas out to b = 16.](images/improper-integrals/infinite-tail-still.svg)

## 3. Spike to infinity: stop short at $a$, then let $a$ slide in

The same trick works when the curve shoots up at an edge. $\frac{1}{\sqrt x}$ is infinite at $x = 0$, so start at a
small $a > 0$ instead, then let $a \to 0$:

$$\int_0^1 \frac{1}{\sqrt x}\,dx = \lim_{a \to 0^+} \int_a^1 x^{-1/2}\,dx = \lim_{a \to 0^+} \bigl[2\sqrt x\bigr]_a^1 = \lim_{a \to 0^+} \bigl(2 - 2\sqrt a\bigr) = 2$$

The spike is infinitely tall but so narrow that its area is finite. $\frac1x$ has a wider spike, and its area
is infinite:

$$\int_0^1 \frac1x\,dx = \lim_{a \to 0^+} \bigl[\ln x\bigr]_a^1 = \lim_{a \to 0^+} (-\ln a) = \infty$$

![Animation: two curves with a spike at 0, 1/root x and 1/x, shaded from a left edge a up to 1, with a = 0.5, 0.1, 0.01, 0.0001 and 0.00000001. The area under 1/root x is 2 - 2 root a and settles on 2; the area under 1/x is -ln a and keeps growing.](images/improper-integrals/spike.svg)

| $a$ | $\int_a^1 \frac{1}{\sqrt x}\,dx = 2 - 2\sqrt a$ | $\int_a^1 \frac1x\,dx = -\ln a$ |
|---|---|---|
| 0.5 | 0.586 | 0.693 |
| 0.1 | 1.368 | 2.303 |
| 0.01 | 1.8 | 4.605 |
| 0.0001 | 1.98 | 9.21 |
| $\to 0$ | $\to 2$ (converges) | $\to \infty$ (diverges) |

![Still version: both areas from a = 0.01.](images/improper-integrals/spike-still.svg)

## 4. How fast is fast enough? The $p$-test

Compare everything to the powers $\frac{1}{x^p}$:

| integral | converges when | example that converges | example that diverges |
|---|---|---|---|
| $\int_1^\infty \frac{1}{x^p}\,dx$ (tail) | $p > 1$ | $\frac{1}{x^2}$ gives $1$ | $\frac1x$, $\frac{1}{\sqrt x}$ |
| $\int_0^1 \frac{1}{x^p}\,dx$ (spike) | $p < 1$ | $\frac{1}{\sqrt x}$ gives $2$ | $\frac1x$, $\frac{1}{x^2}$ |

$\frac1x$ ($p = 1$) is exactly on the border, and it diverges both ways. When it converges, the tail gives
$\frac{1}{p - 1}$ and the spike gives $\frac{1}{1 - p}$.

Exponentials such as $e^{-x}$ shrink faster than any power, so their tails always converge:

$$\int_0^\infty e^{-x}\,dx = \lim_{b \to \infty}\bigl[-e^{-x}\bigr]_0^b = \lim_{b \to \infty}\bigl(1 - e^{-b}\bigr) = 1$$

## 5. Where improper integrals show up

They appear whenever you need a **finite total** over something that stretches out forever (in time, space or
possible values), or that spikes to infinity at a single point.

### Probability: infinite tails

In probability, an improper integral is how you guarantee that all possible outcomes add up to **100%** (that is,
$1$), even when there is no hard upper limit on what the outcome could be.

**Probability is area under a curve.** For continuous measurements, like how long a server takes to answer a
request or how long a light bulb lasts, you can't list every possible value. Instead you draw a smooth curve, the
**probability density function** $f(x)$. The probability that a result falls between two numbers is the **area
under the curve** between them:

$$P(1 \le x \le 3) = \int_1^3 f(x)\,dx$$

**Why the curve runs on forever.** Real measurements often have no strict maximum. A server request might
usually take 50 milliseconds. Could it take 10 seconds? Yes, just very unlikely. 10 minutes? Even less likely. 10
hours? Practically never, but not impossible. A model with no hard wall on the right has a tail that gets flatter
and flatter, hugging the $x$-axis forever without ever reaching zero.

**Why that needs an improper integral.** *Some* outcome is certain to happen, so the total area under the whole
curve, from $0$ all the way out to $\infty$, must be $1$. The curve never ends, so the only way to add up all of it
is an improper integral:

$$\int_0^\infty f(x)\,dx = 1$$

**A concrete example: the exponential distribution.** The simplest model of waiting times is
$f(t) = e^{-t}$ for $t \ge 0$.

The chance of a wait between $1$ and $3$ is an ordinary integral:

$$P(1 \le t \le 3) = \int_1^3 e^{-t}\,dt = e^{-1} - e^{-3} \approx 0.318$$

The total is improper. Replace $\infty$ with a temporary edge $b$ and integrate:

$$\int_0^b e^{-t}\,dt = \bigl[-e^{-t}\bigr]_0^b = -e^{-b} - (-e^0) = 1 - \frac{1}{e^b}$$

Then let $b \to \infty$:

$$\lim_{b \to \infty} \Bigl(1 - \frac{1}{e^b}\Bigr) = 1 - 0 = 1$$

The curve stretches out forever, but its height drops so quickly that the infinite tail holds only a finite amount
of area, and the whole thing adds up to exactly $1$:

![Animation: the exponential density e to the minus t. First the area between 1 and 3 is shaded, the probability 0.318. Then the area from 0 to b is shaded for b = 1, 2, 3, 5 and 8, giving 0.632, 0.865, 0.950, 0.993 and 0.99966, while the red tail beyond b shrinks and a bar fills towards 100 percent. In the limit the total area is exactly 1.](images/improper-integrals/exponential-total.svg)

| edge $b$ | area from $0$ to $b$: $1 - e^{-b}$ | still in the tail: $e^{-b}$ |
|---|---|---|
| 1 | 0.632 | 0.368 |
| 2 | 0.865 | 0.135 |
| 3 | 0.950 | 0.050 |
| 5 | 0.993 | 0.0067 |
| 8 | 0.99966 | 0.00034 |
| $\to \infty$ | $\to 1$ | $\to 0$ |

![Still version: the area from 0 to 3, with 5 percent left in the tail.](images/improper-integrals/exponential-total-still.svg)

**With real units.** A server whose response times are exponential with an average of 50 ms has density
$f(t) = \frac{1}{50}e^{-t/50}$, with $t$ in milliseconds. The chance of a response slower than $T$ is the tail:

$$P(t > T) = \int_T^\infty \frac{1}{50}e^{-t/50}\,dt = e^{-T/50}$$

That is about $2 \times 10^{-9}$ for 1 second and $10^{-87}$ for 10 seconds: practically zero, but never exactly
zero. (Real response times usually have heavier tails than this simple model, so slow requests are more common in
practice. The integral works the same way.)

**In general,** with rate $\lambda$ the density is $f(x) = \lambda e^{-\lambda x}$:

$$\int_0^\infty \lambda e^{-\lambda x}\,dx = \lim_{b \to \infty}\bigl[-e^{-\lambda x}\bigr]_0^b = 1, \qquad \text{mean} = \int_0^\infty x \cdot \lambda e^{-\lambda x}\,dx = \frac1\lambda$$

The **normal distribution** (bell curve) has tails on both sides, from $-\infty$ to $\infty$. Its total of $1$
depends on $\int_{-\infty}^{\infty} e^{-x^2}\,dx = \sqrt\pi$, worked out in [gaussian-integral.md](gaussian-integral.md).
See also [probability-distributions.md](probability-distributions.md).

### Physics: escape velocity

To find the energy needed to free a rocket from Earth's gravity, add up the force from the surface ($r = R$) all
the way out to infinity:

$$W = \int_R^\infty \frac{GMm}{r^2}\,dr = \lim_{b \to \infty} GMm\Bigl[-\frac1r\Bigr]_R^b = GMm\Bigl(\frac1R - 0\Bigr) = \frac{GMm}{R}$$

The rocket travels an infinite distance, but gravity weakens like $\frac{1}{r^2}$ ($p = 2 > 1$), so the total
energy is finite. Setting $\tfrac12 mv^2 = \frac{GMm}{R}$ gives the escape velocity, about $11.2$ km/s for Earth
(section 8 of [formulas-from-integrals.md](formulas-from-integrals.md)).

### Finance: perpetuities

An asset that pays a steady $C$ per year **forever** (a perpetual bond, a trust fund, land rent) is not worth an
infinite amount today, because money later is worth less than money now. Discounting continuously at rate $r$,
a payment at time $t$ is worth $Ce^{-rt}$ today, so the **present value** is

$$\text{PV} = \int_0^\infty C e^{-rt}\,dt = \lim_{b \to \infty} C\Bigl[-\frac{e^{-rt}}{r}\Bigr]_0^b = \frac{C}{r}$$

The whole infinite tail has the same area as a plain rectangle, $C$ tall and $\frac1r$ wide:

![The curve C e to the minus r t, shaded from 0 out to the right, with a dashed rectangle of height C and width 1/r over its start. The infinite tail has the same area as the rectangle, C/r.](images/improper-integrals/exponential-tail.svg)

Paying 1 000 a year forever, discounted at 5%, is worth $\frac{1000}{0.05} = 20\,000$ today. The exponential
distribution above has the same shape, which is why its total is a neat $1$.

### Signals: Fourier and Laplace transforms

The **Fourier transform** turns a signal in time (audio, radio, network traffic) into its frequencies by
integrating over all time, from $-\infty$ to $\infty$ (see [fourier.md](fourier.md)). Control systems and circuit
analysis use the **Laplace transform**, from $0$ to $\infty$:

$$\mathcal{L}\{f\}(s) = \int_0^\infty f(t)\,e^{-st}\,dt, \qquad \text{e.g. } \mathcal{L}\{1\}(s) = \int_0^\infty e^{-st}\,dt = \frac1s \quad (s > 0)$$

Both are improper integrals, and the $e^{-st}$ factor is what makes the Laplace one converge.

### Spikes in physics: a pendulum's swing

Spikes appear on *finite* intervals when a formula divides by something that reaches $0$ at an edge. A good
example is the time a pendulum of length $L$ takes to swing, released from an angle $\theta_0$. Energy
conservation gives its speed, and the time is distance ÷ speed, added up:

$$T = 2\sqrt{\frac{2L}{g}}\int_0^{\theta_0} \frac{d\theta}{\sqrt{\cos\theta - \cos\theta_0}}$$

At the far end of the swing ($\theta = \theta_0$) the pendulum stops for an instant, so the speed is $0$ and the
integrand spikes to infinity. The spike behaves like $\frac{1}{\sqrt{\theta_0 - \theta}}$ ($p = \tfrac12 < 1$), so the
time is finite.

- For small swings it gives the familiar $T = 2\pi\sqrt{L/g}$.
- Released from horizontal ($\theta_0 = 90°$), the period is about $1.18$ times longer.

## 6. When it goes wrong

An improper integral only has a value if the limit exists. It can fail in two ways:

- **It grows without bound.** $\int_1^\infty \frac1x\,dx$ and $\int_0^1 \frac1x\,dx$ are both $\infty$. The tail or spike is
  too fat.
- **It never settles.** $\int_0^b \sin x\,dx = 1 - \cos b$ swings between $0$ and $2$ forever as $b \to \infty$, so
  $\int_0^\infty \sin x\,dx$ has no value.

With both edges infinite, split the integral at any point and require **each half** to converge on its own:

$$\int_{-\infty}^{\infty} f(x)\,dx = \int_{-\infty}^{0} f(x)\,dx + \int_0^\infty f(x)\,dx$$

Otherwise you get nonsense like $\int_{-\infty}^\infty x\,dx$ "$= 0$" by symmetry. Each half is infinite, so the
integral diverges.

## Summary

| kind | what's infinite | how to compute | converges when (powers) |
|---|---|---|---|
| infinite range | the length | $\int_a^\infty = \lim_{b \to \infty} \int_a^b$ | tail shrinks faster than $\frac1x$ ($p > 1$) |
| spike | the height at an edge | $\int_0^b = \lim_{a \to 0^+} \int_a^b$ | spike narrower than $\frac1x$ ($p < 1$) |

- An improper integral is an ordinary integral with one more limit on top.
- **Converges** means the limit is a finite number, and that number is the area. **Diverges** means it grows
  forever or never settles.
- Shrinking to $0$ is necessary but not enough: $\frac1x$ shrinks to $0$ and still has infinite area.
- They are everywhere a total stretches over all time, all space or all possible values: probability, escape
  velocity, present value, Fourier and Laplace transforms.
