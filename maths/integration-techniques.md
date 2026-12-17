# Techniques of integration: running the derivative rules backwards

To find $\int_a^b f(x)\,dx$ the quick way, we need a function $F$ whose derivative is $f$ (see
[integrals.md](integrals.md)). Differentiating is mechanical. Going backwards is a puzzle: you are given the
answer and have to work out the question.

Each derivative rule gives us one tool when we run it in reverse:

| Derivative rule | Run backwards | Use it when you see |
|---|---|---|
| power, $e^x$, $\sin x$ … | look it up | a function from the table |
| chain rule | **substitution** | a function *and its derivative* |
| product rule | **integration by parts** | two unrelated things multiplied |

## 1. The ones to know by heart

| $f(x)$ | $\int f(x)\,dx$ | $f(x)$ | $\int f(x)\,dx$ |
|:---:|:---:|:---:|:---:|
| $x^n \; (n \neq -1)$ | $\frac{x^{n+1}}{n+1}$ | $e^x$ | $e^x$ |
| $\frac{1}{x}$ | $\ln \lvert x \rvert$ | $\frac{1}{1 + x^2}$ | $\arctan x$ |
| $\cos x$ | $\sin x$ | $\sin x$ | $-\cos x$ |

Add a constant, $+\,C$, to each one. A constant has slope $0$, so differentiating destroys it and we can't tell
what it was. With limits $a$ and $b$ it cancels, so it only matters when there are none.

## 2. Substitution: the chain rule backwards

The chain rule says the derivative of $F(g(x))$ is $F'(g(x)) \cdot g'(x)$. So if an integral contains some
inner function $g(x)$ **and** its derivative $g'(x)$ as a multiplier, we can undo it. Call the inner function
$u$:

$$\int f(g(x))\,g'(x)\,dx = \int f(u)\,du, \qquad u = g(x), \quad du = g'(x)\,dx$$

### Worked example

$$\int_0^1 2x\,(x^2 + 1)^3\,dx$$

The inner function is $x^2 + 1$, and its derivative $2x$ is sitting right there.

1. **Name it:** $u = x^2 + 1$
2. **Differentiate:** $\frac{du}{dx} = 2x$, so $du = 2x\,dx$
3. **Change the limits too:** $x = 0$ gives $u = 1$, and $x = 1$ gives $u = 2$
4. **Rewrite and integrate:**

$$\int_1^2 u^3\,du = \frac{2^4}{4} - \frac{1^4}{4} = 4 - \frac{1}{4} = 3.75$$

### What is really happening

Substitution changes the ruler along the bottom axis.

![The same area sliced along x and along u. The matching red strips have different widths and heights but the same area.](images/integration-techniques/substitution.svg)

The six strips are the same six strips in both pictures. On the right, each has been stretched sideways by a
factor of about $2x$ and shortened by the same factor. Height × width is unchanged, so each strip keeps its
area. The red strip is $0.973$ in both.

**That is what $du = 2x\,dx$ says:** a step $dx$ along the $x$ ruler is a step $2x$ times as long on the $u$
ruler. It isn't a notational trick. It is the exchange rate between the two widths.

### If the constant is wrong

$\int x\,e^{x^2}\,dx$ has $x$ where we'd like $2x$. Constants can be moved freely, so fix it up:

$$u = x^2, \quad x\,dx = \tfrac{1}{2}\,du \quad\Rightarrow\quad \int x\,e^{x^2}\,dx = \tfrac{1}{2}\int e^u\,du = \tfrac{1}{2}e^{x^2} + C$$

Only constants can be adjusted like this. If an $x$ is missing, as in $\int e^{x^2}\,dx$, substitution doesn't help.

## 3. Integration by parts: the product rule backwards

Start with the product rule and integrate both sides:

$$(uv)' = u'v + uv' \quad\Rightarrow\quad uv = \int v\,du + \int u\,dv$$

Rearranged:

$$\int u\,dv = uv - \int v\,du$$

It doesn't solve the integral. It **swaps** it for a different one, and the hope is that the new one is easier.

### Worked example

$$\int_0^1 x\,e^x\,dx$$

Choose $u = x$, because it gets simpler when differentiated, and $dv = e^x\,dx$, because it's easy to
integrate. Then $du = dx$ and $v = e^x$:

$$\int_0^1 x\,e^x\,dx = \Bigl[x\,e^x\Bigr]_0^1 - \int_0^1 e^x\,dx = (e - 0) - (e - 1) = 1$$

### What is really happening

Plot $u$ against $v$ as $x$ runs from $0$ to $1$. The curve cuts a rectangle in two:

![A rectangle of width e and height 1, cut by a curve into ∫v du on the upper left and ∫u dv on the lower right.](images/integration-techniques/by-parts.svg)

- the whole rectangle: $uv = 1 \cdot e = e$
- the green part: $\int v\,du = e - 1$
- the blue part, which we want: $e - (e - 1) = 1$

So "by parts" means: **can't measure this piece? Measure the other piece and subtract it from the rectangle.**

The full picture, with an animation, the corner rectangle that appears with limits, and more worked
examples, is in [integration-by-parts.md](integration-by-parts.md).

### Choosing u

Pick as $u$ whichever comes first in this list. The earlier ones improve when differentiated, and the later
ones are easy to integrate:

1. **L**ogs: $\ln x$
2. **I**nverse trig: $\arctan x$
3. **A**lgebra: $x$, $x^2$
4. **T**rig: $\sin x$
5. **E**xponentials: $e^x$

"LIATE" is a rule of thumb, not a law, but it's right most of the time.

### A neat trick: ln x

There seems to be no product in $\int \ln x\,dx$. Use $1$ as the other factor: $u = \ln x$, $dv = 1\,dx$:

$$\int \ln x\,dx = x\ln x - \int x \cdot \frac{1}{x}\,dx = x \ln x - x + C$$

## 4. Which tool?

Ask in this order:

1. **Is it in the table?** Maybe after expanding or splitting it up. $\int (x+1)^2\,dx$ is just
   $\int (x^2 + 2x + 1)\,dx$.
2. **Is there an inner function whose derivative is also there?** Substitute.
3. **Are two unrelated kinds of function multiplied?** Use parts.
4. **Is it a fraction of polynomials?** Split it up (section 5).
5. **None of these?** It may have no formula at all (section 6).

| Integral | Tool | Why |
|---|---|---|
| $\int \cos x \, e^{\sin x}\,dx$ | substitution, $u = \sin x$ | $\cos x$ is the derivative of $\sin x$ |
| $\int x \cos x\,dx$ | parts, $u = x$ | two unrelated factors |
| $\int \frac{\ln x}{x}\,dx$ | substitution, $u = \ln x$ | $\frac{1}{x}$ is the derivative of $\ln x$ |
| $\int x^2 e^x\,dx$ | parts, twice | each round lowers the power by 1 |

**Always check by differentiating your answer.** It is quick, and you should get back exactly what you started
with. For example, $(xe^x - e^x)' = e^x + xe^x - e^x = xe^x$ ✓

## 5. Going further: two more moves

**Going round in a circle.** Apply parts twice to $I = \int e^x \sin x\,dx$ and the original integral comes back:

$$I = e^x \sin x - e^x \cos x - I$$

That looks like failure, but it's an equation with $I$ as the unknown. Solve it:

$$I = \tfrac{1}{2}e^x(\sin x - \cos x) + C$$

**Partial fractions.** Split an awkward fraction into simple ones that each give a log:

$$\frac{1}{x^2 - 1} = \frac{1}{2}\left(\frac{1}{x-1} - \frac{1}{x+1}\right) \quad\Rightarrow\quad \int \frac{dx}{x^2-1} = \frac{1}{2}\ln\left|\frac{x-1}{x+1}\right| + C$$

## 6. When no technique works

Every function built from the usual pieces has a derivative built from the usual pieces. Integrals aren't so
kind. These have been **proved** to have no formula in terms of powers, roots, exponentials, logs and trig:

$$\int e^{-x^2}\,dx \qquad \int \frac{\sin x}{x}\,dx \qquad \int \frac{1}{\ln x}\,dx$$

The areas still exist. They just have to be found in other ways: adding up thin rectangles numerically, or using
a [Taylor series](taylor-series.md). The first one is the bell curve, and it matters so much that its area has
its own tables and its own function: see [probability-distributions.md](probability-distributions.md).

## Summary

| | Substitution | By parts |
|---|---|---|
| Reverses | the chain rule | the product rule |
| Formula | $\int f(g(x))\,g'(x)\,dx = \int f(u)\,du$ | $\int u\,dv = uv - \int v\,du$ |
| Picture | change the ruler: same area, new widths | rectangle minus the other piece |
| Look for | a function next to its derivative | two unrelated factors |
| Common slip | forgetting to change the limits | choosing $u$ so the new integral is worse |
