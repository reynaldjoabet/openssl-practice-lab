# Probability distributions: area is probability

Roll a die and you can list every outcome with its probability. But what is the probability that a person is
*exactly* 170 cm tall, meaning 170.000000… with zeros for ever? It is zero, and the same is true of every other
exact height. Yet people do have heights.

The way out is to stop asking about single values and ask about **ranges**. Draw a curve, and let the area under
it be the probability:

$$P(a \le X \le b) = \int_a^b f(x)\,dx$$

$X$ is the random quantity, and $f$ is its **probability density function**.

## 1. From bars to a curve

Roll dice and add them up:

![Totals of 1, 2 and 10 dice. One die is flat, two make a triangle, and ten make a bell shape.](images/probability-distributions/dice.svg)

Each bar is $1$ wide and as tall as its probability, so its **area** is its probability too. The chance of a total
from 30 to 40 is the area of those eleven bars.

With many narrow bars, the outline is nearly a smooth curve. Adding bars turns into integrating, which is the
same step from $\sum$ to $\int$ as in [integrals.md](integrals.md).

## 2. Density is not probability

The height $f(x)$ is not the probability of $x$. It is probability **per unit of width**, the way the density of
a material is mass per unit of volume. You have to multiply by a width to get a probability:

$$P(x \le X \le x + dx) \approx f(x)\,dx$$

This clears up two puzzles:

- **Why does an exact value have probability 0?** Its width is $0$, so the rectangle has no area. Zero
  probability here doesn't mean impossible.
- **Can $f(x)$ be more than 1?** Yes. If $X$ is spread evenly between $0$ and $0.5$, then $f(x) = 2$ there. The
  area is $2 \times 0.5 = 1$, which is fine.

A density only has to obey two rules: it is never negative, and its total area is $1$.

$$f(x) \ge 0, \qquad \int_{-\infty}^{\infty} f(x)\,dx = 1$$

## 3. The bell curve

The **normal distribution** has two settings: the centre $\mu$ (the mean) and the spread $\sigma$ (the standard
deviation).

$$f(x) = \frac{1}{\sigma\sqrt{2\pi}}\;e^{-\frac{1}{2}\left(\frac{x-\mu}{\sigma}\right)^2}$$

It is less scary in pieces:

| Piece | Job |
|---|---|
| $\frac{x - \mu}{\sigma}$ | how far from the centre, counted in standard deviations |
| squared | treats left and right the same |
| $e^{-\frac{1}{2}(\ldots)}$ | highest at the centre, dropping off very fast on both sides |
| $\frac{1}{\sigma\sqrt{2\pi}}$ | scales the total area to exactly $1$ |

![The bell curve with 68.3% of the area within 1 standard deviation, 95.4% within 2 and 99.7% within 3.](images/probability-distributions/bell.svg)

These percentages are the same for **every** normal distribution, whatever $\mu$ and $\sigma$ are.

## 4. A worked example

Suppose heights are normal with $\mu = 170$ cm and $\sigma = 10$ cm. What fraction of people are between 165 and
180 cm?

![The bell curve centred on 170, with the area from 165 to 180 shaded: 0.533.](images/probability-distributions/heights.svg)

**Step 1: convert to standard deviations from the mean** (the *z-score*), $z = \frac{x - \mu}{\sigma}$:

$$\frac{165 - 170}{10} = -0.5, \qquad \frac{180 - 170}{10} = 1$$

This is a [substitution](integration-techniques.md): it changes the ruler along the bottom and leaves the area
alone. Every normal problem becomes a question about the one standard curve, with $\mu = 0$ and $\sigma = 1$.

**Step 2: look up the area to the left of each one,** written $\Phi(z)$:

$$P(165 \le X \le 180) = \Phi(1) - \Phi(-0.5) = 0.8413 - 0.3085 = 0.5328$$

About **53%**. This is the same $F(b) - F(a)$ as in any integral.

## 5. Nobody has a formula for that area

$e^{-x^2/2}$ has no antiderivative made of ordinary functions, which is why $\Phi$ comes from a table or a
computer. But we can always go back to rectangles. This is the area within one standard deviation, with heights
measured at the midpoints:

| rectangles | area from −σ to σ |
|---:|---:|
| 2 | 0.704131 |
| 4 | 0.687806 |
| 10 | 0.683498 |
| 100 | 0.682698 |
| exact | 0.682689 |

So the famous "68%" is just a sum of thin rectangles.

Software usually calls a close relative, the *error function*: $\Phi(z) = \frac{1}{2}\left(1 + \operatorname{erf}\frac{z}{\sqrt{2}}\right)$.

## 6. Mean and spread are integrals too

For a die, the mean is each value times its probability, added up. For a curve, the probability of a thin slice
is $f(x)\,dx$, so:

$$\mu = \int_{-\infty}^{\infty} x\,f(x)\,dx, \qquad \sigma^2 = \int_{-\infty}^{\infty} (x - \mu)^2 f(x)\,dx$$

- **The mean** is the balance point. Cut the shape out of card, and that's where it would balance.
- **The variance** $\sigma^2$ is the average squared distance from the mean. Its square root $\sigma$ puts it
  back in the original units.

The running total of area is the **cumulative distribution function**, $F(x) = P(X \le x) = \int_{-\infty}^x f(t)\,dt$.
It climbs from $0$ to $1$, and its slope is the density: $F'(x) = f(x)$. That is the fundamental theorem of
calculus again.

## 7. Why the bell turns up everywhere

Look back at the dice. One die is completely flat, yet the total of ten is already a bell. This is the
**central limit theorem**:

> Add up many independent random amounts, none of them dominating, and the total is approximately normal,
> **whatever shape the individual amounts have**, as long as their variance is finite.

The reason is counting. A total of 60 from ten dice can happen one way: all sixes. A total of 35 can happen in
millions of ways, with high and low rolls cancelling. Extremes need everything to line up, and the middle doesn't.

Height is the result of many small genetic and environmental effects added together, so it comes out roughly
normal. So do measurement errors.

**Averages settle down slowly.** The average of $n$ independent measurements has spread $\frac{\sigma}{\sqrt{n}}$. To halve
the uncertainty you need four times the data.

## 8. Not everything is a bell

| Distribution | Density | Typical use |
|---|---|---|
| uniform | $\frac{1}{b-a}$ on $[a, b]$ | any value equally likely |
| exponential | $\lambda e^{-\lambda x}$ for $x \ge 0$ | waiting time until the next event |
| normal | section 3 | sums of many small effects |

The exponential is one we *can* integrate by hand. If requests arrive at random at an average of $\lambda = 2$ per
second, the chance that the next one comes within half a second is

$$\int_0^{0.5} 2e^{-2x}\,dx = \Bigl[-e^{-2x}\Bigr]_0^{0.5} = 1 - e^{-1} \approx 0.632$$

**Don't assume a bell where there isn't one.** Incomes, file sizes and response times often have long tails.
For a normal curve, 10 standard deviations away essentially never happens. With a long tail it does, and a model
that assumes a bell will badly underestimate it. This is one reason to track the 99th percentile of response
times and not just the average.

## 9. Going further: where √(2π) comes from

Why would a circle's $\pi$ appear in a bell curve? We need the total area $I = \int_{-\infty}^{\infty} e^{-x^2/2}\,dx$.
It can't be done directly, but its **square** can. Multiply two copies, one in $x$ and one in $y$:

$$I^2 = \int_{-\infty}^{\infty}\int_{-\infty}^{\infty} e^{-(x^2 + y^2)/2}\,dx\,dy$$

Now it's the volume under a round hill, and $x^2 + y^2 = r^2$ is the squared distance from the centre. Slice the
hill into thin rings instead of squares. A ring of radius $r$ has circumference $2\pi r$, which is where $\pi$ gets in:

$$I^2 = \int_0^\infty e^{-r^2/2}\;2\pi r\,dr = 2\pi\Bigl[-e^{-r^2/2}\Bigr]_0^\infty = 2\pi$$

So $I = \sqrt{2\pi}$, and dividing by it makes the area $1$. The ring brought in an extra factor $r$, which is
exactly what substitution needed and what was missing in one dimension.

The full story, with pictures, a proof that the infinite limits are safe, and what follows from it, is in
[gaussian-integral.md](gaussian-integral.md).

## Summary

| Idea | In short |
|---|---|
| Probability of a range | area under the density: $\int_a^b f(x)\,dx$ |
| Height of the curve | probability per unit of width, not a probability |
| Total area | always $1$ |
| z-score | distance from the mean in standard deviations |
| 68 – 95 – 99.7 | area within 1, 2 and 3 standard deviations of a normal |
| Central limit theorem | sums of many independent effects look normal |
