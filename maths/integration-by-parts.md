# Integration by parts is a rectangle

The formula

$$\int u\,dv = uv - \int v\,du$$

looks like algebra to memorise. It is really a picture: **one curve cuts a rectangle into two pieces**, and
if you know the rectangle and one piece, you know the other.

Contents:

1. [Read one curve two ways](#1-read-one-curve-two-ways)
2. [The two areas fill a rectangle](#2-the-two-areas-fill-a-rectangle)
3. [With limits: cut out the corner](#3-with-limits-cut-out-the-corner)
4. [Why it works: the product rule is a growing rectangle](#4-why-it-works-the-product-rule-is-a-growing-rectangle)
5. [Worked example: x times e to the x](#5-worked-example-x-times-e-to-the-x)
6. [Two more examples](#6-two-more-examples)
7. [Choosing u](#7-choosing-u)
8. [Summary](#summary)

Related notes: [integration-techniques.md](integration-techniques.md) (substitution and parts side by side),
[integrals.md](integrals.md) (an integral is an area made of thin strips).

---

## 1. Read one curve two ways

Take two quantities $u$ and $v$ that both change as $x$ runs from $a$ to $b$. Put $u$ along the bottom
and $v$ up the side. As $x$ moves, the point $(u, v)$ traces a rising curve.

That curve can be read in **two directions**:

| Read it… | Strips | One strip | Add them up |
|---|---|---|---|
| along the bottom | vertical | height $v$, width $du$ | $\int v\,du$, the area **under** the curve |
| up the side | horizontal | length $u$, height $dv$ | $\int u\,dv$, the area **to the left** of the curve |

It is the same curve both times. Only the direction of slicing changes.

![Animation: vertical strips fill the area under a rising curve (integral of v du, blue), then horizontal strips fill the area to its left (integral of u dv, orange). Together they fill the big rectangle, minus a small grey corner below and left of the start point.](images/integration-by-parts/parts-rectangle.svg)

*Still version, at the step where the two pieces fill the rectangle:*

![Still: the blue area under the curve and the orange area to its left fill the dashed rectangle of width u(b) and height v(b), except for the grey corner rectangle u(a) times v(a).](images/integration-by-parts/parts-rectangle-still.svg)

## 2. The two areas fill a rectangle

Suppose first that the curve starts at the origin, so $u = 0$ and $v = 0$ at the start.

- The blue piece is everything **below** the curve.
- The orange piece is everything **left** of the curve.

Neither overlaps the other, and together they leave no gaps. So they fill the whole rectangle of
width $u$ and height $v$:

$$\int v\,du + \int u\,dv = uv$$

Move one piece across the equals sign and you have the rule:

$$\boxed{\int u\,dv = uv - \int v\,du}$$

> Can't measure the orange piece? Measure the blue piece and take it away from the rectangle.

## 3. With limits: cut out the corner

Usually the curve doesn't start at the origin. At $x = a$ it already sits at $(u(a), v(a))$, so it
**starts higher and further right**.

Now the blue and orange pieces fill the big rectangle **except a small corner**. That corner is the
rectangle below and to the left of the start point: width $u(a)$, height $v(a)$.

| Piece | Area |
|---|---|
| big rectangle, up to the end point | $u(b)\,v(b)$ |
| grey corner, up to the start point | $u(a)\,v(a)$ |
| blue + orange | $u(b)\,v(b) - u(a)\,v(a) = \Bigl[uv\Bigr]_a^b$ |

So

$$\int_a^b v\,du + \int_a^b u\,dv = \Bigl[uv\Bigr]_a^b$$

and, moving the blue piece across,

$$\boxed{\int_a^b u\,dv = \Bigl[uv\Bigr]_a^b - \int_a^b v\,du}$$

The square bracket $\bigl[uv\bigr]_a^b$ is not a new idea. It is simply **big rectangle minus corner**.

> **Does the curve have to rise?** No. The picture is easiest with a rising curve, but the formula holds
> for any curve, as long as areas are signed: a strip counts as negative when $du$ or $dv$ is negative.

## 4. Why it works: the product rule is a growing rectangle

The picture is the product rule, added up. Take a rectangle of width $u$ and height $v$, and let both
grow a little:

![A u by v rectangle grows by a strip v du on the right, a strip u dv on top, and a tiny corner du dv.](images/integration-by-parts/parts-product-rule.svg)

The new area is the old one plus two strips plus a tiny corner:

$$d(uv) = u\,dv + v\,du + du\,dv$$

The corner is tiny × tiny. When $du$ and $dv$ shrink it vanishes much faster than the strips (halve
both and the strips halve, but the corner quarters), so in the limit:

$$d(uv) = u\,dv + v\,du$$

This is the product rule $(uv)' = u'v + uv'$ written with $d$'s. Now add up every small step from
$x = a$ to $x = b$:

- the left side adds up to the **total growth** of the rectangle, $\bigl[uv\bigr]_a^b$;
- the right side adds up to the orange strips plus the blue strips.

That is exactly the picture in section 3.

| Derivative rule | Integral rule | Picture |
|---|---|---|
| chain rule | substitution | stretch the $x$-axis |
| product rule | **by parts** | a rectangle cut by a curve |

## 5. Worked example: x times e to the x

$$\int x\,e^x\,dx$$

There are two unrelated factors, so try parts.

**Choose the pieces.**

| | Choice | Then |
|---|---|---|
| $u$ | $x$, which gets simpler when differentiated | $du = dx$ |
| $dv$ | $e^x\,dx$, which is easy to integrate | $v = e^x$ |

**Apply the rule.**

$$\int x\,e^x\,dx = x\,e^x - \int e^x\,dx = x\,e^x - e^x + C = (x - 1)\,e^x + C$$

The hard integral $\int x\,e^x\,dx$ was swapped for the easy one $\int e^x\,dx$.

**Check by differentiating**, using the product rule:

$$\frac{d}{dx}\Bigl[(x - 1)\,e^x\Bigr] = 1 \cdot e^x + (x - 1)\,e^x = x\,e^x \quad\checkmark$$

### The picture

Here $u = x$ runs along the bottom and $v = e^x$ up the side, so the curve is just $v = e^u$. The blue
piece is $\int v\,du = \int e^x\,dx$, which we can do. The orange piece is $\int u\,dv = \int x\,e^x\,dx$,
which is what we want.

![Two panels for u = x and v = e^x. Left, x from 0 to 1: blue 1.718, orange 1.000, rectangle 2.718, no corner. Right, x from 1 to 2: blue 4.671, orange 7.389, rectangle 14.778, corner 2.718.](images/integration-by-parts/parts-xex.svg)

**From 0 to 1, where the curve starts on the v-axis.** At $x = 0$, $u = 0$, so the corner has width $0$
and vanishes.

| Piece | Calculation | Value |
|---|---|---|
| rectangle | $u(1)\,v(1) = 1 \cdot e$ | $2.718$ |
| corner | $u(0)\,v(0) = 0 \cdot 1$ | $0$ |
| blue, $\int_0^1 e^x\,dx$ | $e - 1$ | $1.718$ |
| **orange**, $\int_0^1 x\,e^x\,dx$ | $2.718 - 0 - 1.718$ | **$1$** |

$$\int_0^1 x\,e^x\,dx = \Bigl[x\,e^x\Bigr]_0^1 - \int_0^1 e^x\,dx = (e - 0) - (e - 1) = 1$$

**From 1 to 2, where the curve starts higher.** At $x = 1$ the curve is already at $(1, e)$, so we cut out
a corner of $1 \times e$.

| Piece | Calculation | Value |
|---|---|---|
| rectangle | $u(2)\,v(2) = 2e^2$ | $14.778$ |
| corner | $u(1)\,v(1) = 1 \cdot e$ | $2.718$ |
| blue, $\int_1^2 e^x\,dx$ | $e^2 - e$ | $4.671$ |
| **orange**, $\int_1^2 x\,e^x\,dx$ | $14.778 - 2.718 - 4.671$ | **$7.389$** |

$$\int_1^2 x\,e^x\,dx = \Bigl[x\,e^x\Bigr]_1^2 - \int_1^2 e^x\,dx = (2e^2 - e) - (e^2 - e) = e^2 \approx 7.389$$

The antiderivative agrees: $\bigl[(x - 1)\,e^x\bigr]_1^2 = e^2 - 0 = e^2$.

### The wrong choice

Swap the roles: $u = e^x$ and $dv = x\,dx$, so $du = e^x\,dx$ and $v = \tfrac{x^2}{2}$:

$$\int x\,e^x\,dx = \frac{x^2}{2}\,e^x - \int \frac{x^2}{2}\,e^x\,dx$$

This is still true, but the new integral has $x^2$ in place of $x$, so it is **harder** than the one we
started with. The rectangle trick only helps when the other piece is easier to measure.

## 6. Two more examples

### The integral of ln x: the same picture turned over

$\int \ln x\,dx$ shows no product. Use $1$ as the second factor: $u = \ln x$ and $dv = dx$, so
$du = \tfrac{1}{x}\,dx$ and $v = x$:

$$\int \ln x\,dx = x\ln x - \int x \cdot \frac{1}{x}\,dx = x \ln x - x + C$$

From $1$ to $e$, $u = \ln x$ runs from $0$ to $1$ and $v = x$ runs from $1$ to $e$. That is **the same
curve** as $e^x$ on $[0, 1]$, because $v = e^u$ and $u = \ln v$ are the same set of points. The blue and
orange pieces simply swap roles:

| Piece | $\int x\,e^x$ on $[0, 1]$ | $\int \ln x$ on $[1, e]$ |
|---|---|---|
| rectangle | $1 \cdot e = 2.718$ | $1 \cdot e = 2.718$ |
| piece we can do | $\int e^x\,dx = 1.718$ | $\int x \cdot \tfrac{1}{x}\,dx = e - 1 = 1.718$ |
| piece we want | $1$ | $\bigl[x\ln x - x\bigr]_1^e = 0 - (-1) = 1$ |

### The integral of x cos x

Take $u = x$ and $dv = \cos x\,dx$, so $du = dx$ and $v = \sin x$:

$$\int x\cos x\,dx = x \sin x - \int \sin x\,dx = x\sin x + \cos x + C$$

On $[0, \tfrac{\pi}{2}]$: the rectangle is $\tfrac{\pi}{2} \cdot 1 = 1.571$, there is no corner because
$u(0) = 0$, and the blue piece is $\int_0^{\pi/2} \sin x\,dx = 1$. So the orange piece is
$1.571 - 1 = 0.571$, which matches $\bigl[x\sin x + \cos x\bigr]_0^{\pi/2} = \tfrac{\pi}{2} - 1$.

## 7. Choosing u

The rule only helps if the swapped integral $\int v\,du$ is easier. So choose:

- $u$: something that gets **simpler** when differentiated;
- $dv$: something you can **integrate** easily.

The rule of thumb LIATE gives the order of preference for $u$: **L**ogs, **I**nverse trig, **A**lgebra
($x$, $x^2$), **T**rig, **E**xponentials. See [integration-techniques.md](integration-techniques.md#choosing-u).

| Integral | $u$ | $dv$ | Result |
|---|---|---|---|
| $\int x\,e^x\,dx$ | $x$ | $e^x\,dx$ | $(x - 1)\,e^x + C$ |
| $\int \ln x\,dx$ | $\ln x$ | $dx$ | $x\ln x - x + C$ |
| $\int x \cos x\,dx$ | $x$ | $\cos x\,dx$ | $x \sin x + \cos x + C$ |
| $\int x^2 e^x\,dx$ | $x^2$ (apply twice) | $e^x\,dx$ | $(x^2 - 2x + 2)\,e^x + C$ |

## Summary

- Plot $u$ along the bottom and $v$ up the side. A single curve splits the rectangle into two pieces:
  - **under** the curve: $\int v\,du$, from vertical strips;
  - **left of** the curve: $\int u\,dv$, from horizontal strips.
- The two pieces fill the rectangle $uv$, so $\int u\,dv = uv - \int v\,du$.
- With limits, the curve starts at $(u(a), v(a))$. Cut out that corner:
  $\int_a^b u\,dv = \bigl[uv\bigr]_a^b - \int_a^b v\,du$.
- It is the product rule $d(uv) = u\,dv + v\,du$, added up; the tiny corner $du\,dv$ drops out in the limit.
- $\int x\,e^x\,dx = (x - 1)\,e^x + C$. On $[0, 1]$ the area is $1$; on $[1, 2]$ it is $e^2$.
