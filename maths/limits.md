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

| Idea | The limit behind it |
|---|---|
| derivative | $\displaystyle\lim_{h \to 0} \frac{f(x+h) - f(x)}{h}$ |
| integral | $\displaystyle\lim_{n \to \infty} \sum_{i=1}^{n} f(x_i)\,\Delta x$ |
| the number $e$ | $\displaystyle\lim_{n \to \infty} \left(1 + \frac{1}{n}\right)^n$ |
| infinite series | $\displaystyle\lim_{N \to \infty} \sum_{k=0}^{N} a_k$ |

## Summary

| Question | Answer |
|---|---|
| What is a limit? | the value a function closes in on, not its value at the point |
| When does it exist? | both sides close in on the same finite number |
| What does $\frac{0}{0}$ mean? | "not finished yet": simplify or squeeze |
| What does $\lim = \infty$ mean? | it grows past every number, so there is no finite limit |

Next: [derivatives.md](derivatives.md)
