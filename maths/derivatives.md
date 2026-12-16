# Derivatives: the slope of a curve at a single point

A straight line has one slope: how far it goes up divided by how far it goes along. A curve is steeper in some
places than in others, so its slope changes from point to point.

But what is the slope **at a point**? Slope needs two points, and here we only have one. The way out: take a
second point very close by, then slide it in and see what number the slope approaches.

$$f'(x) = \lim_{h \to 0} \frac{f(x + h) - f(x)}{h}$$

The example throughout is $f(x) = x^2$ at $x = 1$. The slope there turns out to be $2$.

## 1. Zoom in

![x² near x = 1 at three zoom levels. At the closest, the curve and the straight line of slope 2 look the same.](images/derivatives/zoom.svg)

The curve is blue and the dashed line has slope $2$. The closer we look, the harder they are to tell apart.
Curves like this are called **smooth**: under enough magnification, they look straight. The slope of that
straight line is the derivative.

## 2. Two points, sliding together

Pick a second point a distance $h$ to the right, and draw the line through both. Its slope is rise over run:

$$\text{slope} = \frac{f(1 + h) - f(1)}{h}$$

![Lines through x = 1 and a second point. As h shrinks from 1 to 0.5, the line tilts down towards the tangent of slope 2.](images/derivatives/secants.svg)

| h | f(1 + h) | slope |
|---:|---:|---:|
| 1 | 4 | 3 |
| 0.5 | 2.25 | 2.5 |
| 0.1 | 1.21 | 2.1 |
| 0.01 | 1.0201 | 2.01 |
| 0.001 | 1.002001 | 2.001 |

The slopes head for $2$. The line they settle on is the **tangent**.

## 3. Taking the limit by hand

Do it for any $x$, not just $1$:

$$\frac{(x+h)^2 - x^2}{h} = \frac{x^2 + 2xh + h^2 - x^2}{h} = \frac{2xh + h^2}{h} = 2x + h$$

Now let $h \to 0$. The leftover $h$ disappears:

$$f'(x) = 2x$$

At $x = 1$ this gives $2$. The table fits too: every slope in it is exactly $2 + h$.

The order matters. Putting $h = 0$ at the start gives $\frac{0}{0}$. We simplify first, while $h$ is still a
real non-zero number, and only then let it shrink. See [limits.md](limits.md).

## 4. The derivative is a new function

$f'(x) = 2x$ gives the slope at *every* point. So a derivative turns one function into another, which reports
how steep the first one is:

![f(x) = x³ − 3x next to its derivative 3x² − 3. The derivative is zero exactly at the peak and the dip.](images/derivatives/slope-function.svg)

- $f' > 0$: $f$ is rising
- $f' < 0$: $f$ is falling
- $f' = 0$: $f$ is momentarily flat

**Finding peaks and dips** comes straight from this: solve $f'(x) = 0$. Here $3x^2 - 3 = 0$ gives $x = \pm 1$,
the two red dots. Flat doesn't always mean a peak or dip, though: $x^3$ is flat at $0$ and then carries on
rising.

**Two notations, same thing.** $f'(x)$ is short. $\frac{dy}{dx}$ is a reminder of where it came from: a tiny
change in $y$ divided by the tiny change in $x$ that caused it. $\frac{\Delta y}{\Delta x}$ is the same ratio
before the limit.

**$dx$ alone is not a rate.** $dx$ is a tiny change in $x$: how far you step along the axis, a width.
$\frac{dy}{dx}$ is a rate of change: how much $y$ changes per step in $x$, a ratio of two tiny changes. In an
integral, $dx$ appears alone, as the width of each piece (see
[integrals.md](integrals.md#dx-is-a-width-not-a-rate)).

## 5. The rules

Nobody takes limits every time. A few results cover most functions:

| Function | Derivative | Function | Derivative |
|:---:|:---:|:---:|:---:|
| $c$ (constant) | $0$ | $e^x$ | $e^x$ |
| $x^n$ | $n x^{n-1}$ | $\ln x$ | $\frac{1}{x}$ |
| $\sin x$ | $\cos x$ | $\cos x$ | $-\sin x$ |

And three rules for combining them:

| Rule | Formula |
|---|---|
| sum | $(u + v)' = u' + v'$ |
| product | $(uv)' = u'v + uv'$ |
| chain | $\bigl(f(g(x))\bigr)' = f'(g(x)) \cdot g'(x)$ |

### Why the product rule has two terms

Think of $u \cdot v$ as the area of a rectangle, and let both sides grow a little:

![A u by v rectangle growing by a strip on the side, a strip on top, and a tiny corner.](images/derivatives/product-rule.svg)

The extra area is $\Delta u \cdot v + u \cdot \Delta v$, plus a corner $\Delta u \cdot \Delta v$. The corner is
tiny × tiny, so it vanishes in the limit. The two strips are the two terms.

### Why the chain rule multiplies

Think of gears. If $g$ moves 3 times as fast as $x$, and $f$ moves 2 times as fast as $g$, then $f$ moves
$2 \times 3 = 6$ times as fast as $x$.

For example, $(x^2 + 1)^3$ is "something cubed", where the something is $x^2 + 1$:

$$\frac{d}{dx}(x^2 + 1)^3 = \underbrace{3(x^2+1)^2}_{\text{outside}} \cdot \underbrace{2x}_{\text{inside}} = 6x(x^2+1)^2$$

Run backwards, these two rules become the two main ways to integrate: see
[integration-techniques.md](integration-techniques.md).

## 6. What it means in real life

A derivative is a **rate of change**: how much the output changes for each unit of input, right now.

| $f$ | $f'$ |
|---|---|
| position (m) | speed (m/s) |
| speed (m/s) | acceleration (m/s²) |
| charge (C) | current (A) |
| total cost | cost of making one more |

Your car's speedometer shows a derivative. Distance ÷ time gives your *average* speed over a trip. The
speedometer shows the speed at this instant, which is the same calculation over a vanishingly short time.

The second derivative $f''$ is the rate of change of the slope. It is positive where the curve bends upwards
like a cup, and negative where it bends downwards like a cap.

## 7. When there is no derivative

- **Corner:** $|x|$ has slope $-1$ on the left of $0$ and $+1$ on the right. However far you zoom in, the corner
  stays a corner.
- **Jump or hole:** the function must be continuous first.
- **Vertical tangent:** $\sqrt[3]{x}$ at $0$ is infinitely steep.

Continuous does not imply smooth. The Weierstrass function is continuous everywhere and has a derivative
nowhere: zoom in as far as you like and you only find more corners.

## 8. Going further: the best straight-line approximation

Rearranging the definition gives what is often the more useful view:

$$f(x + h) \approx f(x) + f'(x)\,h$$

Near a point, replace the curve by its tangent. To estimate $\sqrt{4.1}$, use $f(x) = \sqrt{x}$ at $x = 4$, where
$f'(x) = \frac{1}{2\sqrt{x}} = \frac{1}{4}$:

$$\sqrt{4.1} \approx 2 + \tfrac{1}{4}(0.1) = 2.025 \qquad (\text{true value } 2.02485)$$

Keep adding correction terms with $h^2$, $h^3$ and so on, and you get [Taylor series](taylor-series.md).

### Derivatives on a computer

A computer can't take $h \to 0$, so it uses a small $h$. Measuring on both sides of the point cancels most of
the error:

$$f'(x) \approx \frac{f(x+h) - f(x-h)}{2h}$$

Errors for the derivative of $\sin x$ at $x = 1$, in ordinary double precision:

| h | one-sided error | two-sided error |
|---:|---:|---:|
| 10⁻¹ | 4.3 × 10⁻² | 9.0 × 10⁻⁴ |
| 10⁻² | 4.2 × 10⁻³ | 9.0 × 10⁻⁶ |
| 10⁻³ | 4.2 × 10⁻⁴ | 9.0 × 10⁻⁸ |
| 10⁻⁵ | 4.2 × 10⁻⁶ | 1.1 × 10⁻¹¹ |
| 10⁻⁸ | 1.4 × 10⁻⁸ | 3.0 × 10⁻⁹ |
| 10⁻¹² | 4.3 × 10⁻⁵ | 1.2 × 10⁻⁵ |
| 10⁻¹⁵ | 1.5 × 10⁻² | 1.5 × 10⁻² |

Smaller is better only up to a point. When $h$ is too small, $f(x+h)$ and $f(x-h)$ agree in almost all their
digits, so subtracting them leaves mostly rounding error.

## Summary

| Step | What we have | In symbols |
|---|---|---|
| 1 | slope between two points | $\frac{f(x+h) - f(x)}{h}$ |
| 2 | slide them together | $h \to 0$ |
| 3 | slope at one point | $f'(x)$ |
| 4 | the same thing, seen as an approximation | $f(x+h) \approx f(x) + f'(x)\,h$ |

Differentiating breaks a total into its rate of change. Integrating adds the rate back up into a total. They
undo each other: see section 8 of [integrals.md](integrals.md).
