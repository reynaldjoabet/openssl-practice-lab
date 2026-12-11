# Taylor series: building curves out of powers of x

How would you work out $\sin(1)$ with only pen and paper? Sine is defined by a circle, and there's no arithmetic
in that. Polynomials such as $1 + 2x - 5x^3$, on the other hand, need nothing but adding and multiplying.

So we build a polynomial that copies the curve. The trick is to make it agree with the curve at **one** point in
every way we can: same height, same slope, same bend, and so on.

$$f(x) = f(0) + f'(0)\,x + \frac{f''(0)}{2!}\,x^2 + \frac{f'''(0)}{3!}\,x^3 + \dots = \sum_{n=0}^{\infty} \frac{f^{(n)}(0)}{n!}\,x^n$$

Here $f^{(n)}$ means "differentiate $n$ times", and $n! = 1 \cdot 2 \cdot 3 \cdots n$. The main example is $\sin x$.

## 1. Copying sin x, one step at a time

Work at $x = 0$ and keep differentiating:

| | value at $0$ |
|---|:---:|
| $f = \sin x$ | $0$ |
| $f' = \cos x$ | $1$ |
| $f'' = -\sin x$ | $0$ |
| $f''' = -\cos x$ | $-1$ |

After four steps the pattern repeats: $0, 1, 0, -1, 0, 1, 0, -1, \ldots$

- **Match the height and slope:** $\sin x \approx x$. This is the tangent line.
- **Match the bend too:** it's $0$ here, so there is nothing to add.
- **Match the third derivative:** $\sin x \approx x - \frac{x^3}{6}$.

Carrying on:

$$\sin x = x - \frac{x^3}{3!} + \frac{x^5}{5!} - \frac{x^7}{7!} + \dots$$

![sin x with its Taylor polynomials of degree 1, 3, 5, 9 and 13. Each one hugs the curve further from 0 before peeling away.](images/taylor-series/sine.svg)

The numbers show the degree. Everything we used came from the single point $x = 0$, yet each new term makes the
copy hold for longer.

## 2. Why divide by n!

Differentiate $x^3$ three times: $\; x^3 \to 3x^2 \to 6x \to 6$. That $6$ is $3 \cdot 2 \cdot 1 = 3!$.

In general, differentiating $x^n$ $n$ times leaves $n!$. We want the $n$-th derivative of our polynomial to be
exactly $f^{(n)}(0)$, so we divide by $n!$ in advance to cancel it.

Every other term stays out of the way. Lower powers have already been differentiated down to $0$, and higher
powers still contain an $x$, which is $0$ at our point. So each coefficient can be set on its own without
disturbing the others.

## 3. How good is it?

Calculating $\sin(1) = 0.84147098\ldots$ and $\sin(3)$:

| up to | value at x = 1 | error at x = 1 | error at x = 3 |
|---|---:|---:|---:|
| $x$ | 1.00000000 | 1.6 × 10⁻¹ | 2.9 |
| $x^3$ | 0.83333333 | 8.1 × 10⁻³ | 1.6 |
| $x^5$ | 0.84166667 | 2.0 × 10⁻⁴ | 3.8 × 10⁻¹ |
| $x^7$ | 0.84146825 | 2.7 × 10⁻⁶ | 5.0 × 10⁻² |
| $x^9$ | 0.84147101 | 2.5 × 10⁻⁸ | 4.2 × 10⁻³ |

Five terms give seven correct decimal places at $x = 1$. Further from $0$, you need more terms for the same
accuracy.

**You can know the error without knowing the answer.** If you stop after the $x^n$ term, the error is at most

$$|\text{error}| \le \frac{M}{(n+1)!}\,|x|^{n+1}$$

where $M$ is the largest size of the next derivative between $0$ and $x$. For sine, $M$ is never more than $1$.
Stopping at $x^7$ also matches the $x^8$ term (which is zero), so use $n = 8$: the error at $x = 1$ is at most
$\frac{1}{9!} = 2.8 \times 10^{-6}$. The table says $2.7 \times 10^{-6}$ ✓

The factorial is what makes this work. $(n+1)!$ eventually outgrows $|x|^{n+1}$ for **any** fixed $x$, so for
sine the error always goes to $0$ in the end.

## 4. The famous ones

| Function | Series | Works for |
|---|---|---|
| $e^x$ | $1 + x + \frac{x^2}{2!} + \frac{x^3}{3!} + \dots$ | all $x$ |
| $\sin x$ | $x - \frac{x^3}{3!} + \frac{x^5}{5!} - \dots$ | all $x$ |
| $\cos x$ | $1 - \frac{x^2}{2!} + \frac{x^4}{4!} - \dots$ | all $x$ |
| $\frac{1}{1-x}$ | $1 + x + x^2 + x^3 + \dots$ | $-1 < x < 1$ |
| $\ln(1+x)$ | $x - \frac{x^2}{2} + \frac{x^3}{3} - \dots$ | $-1 < x \le 1$ |

Some things become obvious:

- Differentiate the series for $e^x$ and each term turns into the one before it, so you get $e^x$ back. That
  is [why $e^x$ is its own derivative](exponential-and-log.md), seen term by term.
- Put $x = 1$ into $e^x$: $\; e = 1 + 1 + \frac{1}{2} + \frac{1}{6} + \dots$. Going up to $\frac{1}{10!}$ already
  gives $2.7182818$.
- $\sin x$ has only odd powers and $\cos x$ only even ones, matching their symmetry.
- For small $x$, $\frac{\sin x}{x} = 1 - \frac{x^2}{6} + \dots \to 1$, the limit from [limits.md](limits.md).

## 5. Some series only work nearby

![Taylor polynomials of ln(1 + x) with 2, 5, 12 and 25 terms. They match up to x = 1 and then fly off, however many terms are used.](images/taylor-series/radius.svg)

For $\ln(1+x)$, more terms help inside the shaded region and make things **worse** outside it.

The reason is at $x = -1$, where $\ln(0)$ drops to $-\infty$. A power series works at equal distances on both
sides of its centre, and it can't get past a place where the function breaks. The trouble one unit to the left
also limits it to one unit on the right. That distance is the **radius of convergence**.

Sometimes the trouble is out of sight. $\frac{1}{1+x^2}$ is smooth for every real $x$, yet its series also stops
working at $1$. The culprits are the complex numbers $x = \pm i$, where $1 + x^2 = 0$. They are exactly one unit
away from $0$.

**The fix** is to start closer to where you need the answer. Expand around $a$ instead of $0$:

$$f(x) = \sum_{n=0}^{\infty} \frac{f^{(n)}(a)}{n!}\,(x - a)^n$$

## 6. How computers calculate sin x

Maths libraries use this idea with two improvements:

1. **Shrink the input first.** Sine repeats and has symmetries, so any $x$ can be reduced to an angle between
   $-\frac{\pi}{4}$ and $\frac{\pi}{4}$. Now the input is always near $0$, where few terms are needed.
2. **Adjust the coefficients.** Taylor is nearly perfect at the centre and worst at the edges. Libraries change
   the coefficients slightly to spread the error evenly over the whole range (a *minimax* polynomial).

A typical double-precision sine uses a polynomial up to $x^{13}$, with coefficients very close to $\frac{1}{3!}$,
$\frac{1}{5!}$ and so on. Some hardware uses other methods, such as lookup tables or CORDIC.

## 7. Going further

**Euler's formula.** Put $ix$ into the series for $e^x$, using $i^2 = -1$, $i^3 = -i$, $i^4 = 1$:

$$e^{ix} = \underbrace{\left(1 - \frac{x^2}{2!} + \frac{x^4}{4!} - \dots\right)}_{\cos x} + i\underbrace{\left(x - \frac{x^3}{3!} + \frac{x^5}{5!} - \dots\right)}_{\sin x}$$

So $e^{ix} = \cos x + i \sin x$. At $x = \pi$ this becomes $e^{i\pi} = -1$. It is the basis of
[fourier.md](fourier.md).

**Integrating the impossible.** $\int e^{-x^2}\,dx$ has no ordinary formula, but its series can be integrated
one term at a time:

$$\int_0^x e^{-t^2}\,dt = x - \frac{x^3}{3} + \frac{x^5}{5 \cdot 2!} - \frac{x^7}{7 \cdot 3!} + \dots$$

**A function Taylor can't see.** Let $f(x) = e^{-1/x^2}$, with $f(0) = 0$. It is so flat at $0$ that *every*
derivative there is $0$. Its Taylor series is $0 + 0 + 0 + \dots$, which converges perfectly, to the wrong
function. So a series can converge and still not equal $f$. Functions that do equal their series are called
**analytic**, and fortunately that includes nearly all the ones you meet in practice.

## Summary

| Idea | In short |
|---|---|
| What it is | a polynomial that matches all the derivatives at one point |
| Why $n!$ | it cancels the factor left by differentiating $x^n$ $n$ times |
| Accuracy | best near the centre, and improves with more terms |
| Limits | only works within the radius of convergence |
| Used for | calculating functions, approximating, limits, hard integrals |
