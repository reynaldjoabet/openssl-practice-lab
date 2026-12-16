# Double integrals: the inner integral, and swapping dy dx for dx dy

Two things you may have noticed:

1. In $\int\!\!\int f\,dy\,dx$, the inner integral can be worked out **on its own**, as if it were an ordinary single
   integral.
2. $dy\,dx$ can often be changed into $dx\,dy$.

Both are true. The first always works. The second works for any well-behaved function, but the limits have to be
rewritten, and they can't simply be carried across. These notes show why, and go through every situation you are
likely to meet. They build on sections 2 and 3 of [multiple-integrals.md](multiple-integrals.md).

## 1. Reading the notation

$$\int_{0}^{2}\!\!\int_{0}^{1} (x + y)\,dy\,dx \quad=\quad \int_0^2 \underbrace{\left(\int_0^1 (x + y)\,dy\right)}_{\text{inner: done first}} dx$$

It works like brackets. The innermost $d$ (here $dy$) goes with the innermost $\int$ sign, and that one is done
first. The written order of $dy\,dx$ is the order of the work, from the inside out.

## 2. The inner integral on its own

**Why it's allowed.** While you do the inner integral, the outer variable is standing still. In
$\int_0^1 (x + y)\,dy$, you're adding things up along one vertical strip, and along that strip $x$ doesn't
change. So $x$ is just a number, like $5$ or $\pi$, and the inner integral is an ordinary single integral.

It's the integral version of a [partial derivative](partial-derivatives.md): freeze every variable except one.

### Watch it happen

The region is the rectangle $0 \le x \le 2$, $0 \le y \le 1$, and the height above it is $x + y$. The animation
plays the whole double integral $\int_0^2 \int_0^1 (x + y)\,dy\,dx$ in slow motion, one strip at a time:

![Animation in three panels. Left: a vertical strip sits at a fixed x while a dot climbs it from y = 0 to y = 1. Middle: the height x + y along that strip, with the area underneath filling in as the dot climbs. Right: each finished slice area becomes a bar, and the bars add up to 3.](images/order-of-integration/inner-integral-animated.svg)

1. **Left: choose a strip.** The strip jumps to $x = 0.25$ and then **stays put**. Only the dot moves, from $y = 0$ to
   $y = 1$. That dot is the inner variable. The strip's position, $x$, is the frozen outer variable.
2. **Middle: the inner integral.** As the dot climbs, it reads off the height $x + y$. With $x$ frozen at $0.25$,
   that's $0.25 + y$: a straight line in $y$ alone, exactly like $5 + y$ would be. The area filling in underneath is
   $\int_0^1 (0.25 + y)\,dy = 0.75$.
3. **Right: the outer integral.** That area becomes one bar, at $x = 0.25$. Then the strip moves on to
   $x = 0.75$, $1.25$ and $1.75$, and the same thing happens with a different frozen number each time. The four bars
   add up to $3$, the answer we work out below.

At every moment of the animation only **one** thing is moving. That is all "integrate with respect to $y$" means:
$y$ moves and everything else waits.

(The four strips here are $0.5$ wide, to keep the animation slow enough to follow. The real integral uses
infinitely thin strips, but because the bars' heights lie on a straight line, four strips already give exactly
$3$.)

### The same slice in 3D

![The solid under z = x + y, cut at x = 1.25. The red cut face is a trapezoid whose height rises from 1.25 at the front to 2.25 at the back.](images/order-of-integration/inner-integral-slice.svg)

Cut the solid at one value of $x$ and look at the cut face. Every point on it has the same $x$, so $x$ really is
just a number there. The face's top edge is $z = 1.25 + y$, so the face is a trapezoid, and its area is the inner
integral:

$$\int_0^1 (1.25 + y)\,dy = 1.25 + \tfrac{1}{2} = 1.75$$

### The same thing with algebra

Do it once for a general, frozen $x$, and you get every slice at once:

$$\int_0^1 (x + y)\,dy = \Bigl[\,xy + \tfrac{y^2}{2}\,\Bigr]_{y=0}^{y=1} = x + \tfrac{1}{2}$$

Notice:

- $x$ went through like a constant: $\int x\,dy = xy$, just as $\int 5\,dy = 5y$.
- **$y$ has disappeared from the answer.** Only the outer variable is left. If a $y$ survives, something went wrong.
- The result is the area of the slice at that $x$, so it depends on which slice you're in.

Then finish with an ordinary integral: $\int_0^2 \left(x + \frac{1}{2}\right)dx = 2 + 1 = 3$.

**"On its own" doesn't mean "independent".** The inner integral is done separately, but its answer usually still
depends on the outer variable. Only in the simplest case (Example 1, the bonus) does it turn into a plain number.

**What may appear in the inner limits.** The outer variable is fixed while you work on the inner integral, so it's
allowed: $\int_0^1\!\int_{x^2}^{x} \ldots\,dy\,dx$ is fine. The inner variable is the one being used up, so it is
never allowed in its own limits: $\int_0^{y} \ldots\,dy$ makes no sense. And the outer limits must be plain numbers.

## 3. Why the order can be swapped

A double integral is the limit of a sum of column volumes, one for each little tile. You can add a grid of numbers
row by row or column by column:

![Twelve column volumes. The rows add to 10, 14 and 7, the columns to 6, 9, 7 and 9, and both give 31.](images/order-of-integration/grid.svg)

Rows first or columns first, it's the same 12 numbers, so the total is the same. Integrating $dy$ first is adding up
each column of tiles first, and integrating $dx$ first is adding up each row first. As the tiles shrink, the two
totals stay equal, and so do their limits.

This is **Fubini's theorem**. Section 9 gives its exact conditions, and an example where swapping really does fail.

## 4. The recipe for swapping

The limits describe a **region** of the plane. Swapping means describing the same region with strips running
the other way. Whatever the example, the steps are:

1. **Read the region off the current limits.** Each limit is an edge of it.
2. **Sketch it.** Don't skip this.
3. **Outer limits:** the full range of the new outer variable over the region. These must be numbers.
4. **Inner limits:** fix a value of the outer variable and draw one strip across the region. Where does it enter,
   and where does it leave? Write those edges in terms of the outer variable.
5. **If the entry or exit edge changes partway, split** into separate integrals.

The function itself doesn't change. Only the limits do.

## 5. Example 1: a rectangle (just swap)

$$\int_0^2\!\!\int_0^1 (x + y)\,dy\,dx$$

The limits are all numbers, so the region is the rectangle $0 \le x \le 2$, $0 \le y \le 1$. Every strip, in either
direction, runs the full width or height. **When all the limits are numbers, each set moves with its own
variable:**

$$\int_0^2\!\!\int_0^1 (x + y)\,dy\,dx \;=\; \int_0^1\!\!\int_0^2 (x + y)\,dx\,dy$$

Check the swapped version. The inner integral is now over $x$, so $y$ is the constant:

$$\int_0^2 (x + y)\,dx = 2 + 2y, \qquad \int_0^1 (2 + 2y)\,dy = 2 + 1 = 3 \;✓$$

The first order gave $3$ in section 2 too.

**Watch out:** the limits travel *with their variable*. $\int_0^1\!\int_0^2 \ldots\,dx\,dy$ is right.
$\int_0^2\!\int_0^1 \ldots\,dx\,dy$ is a different rectangle.

**Bonus: when the function splits.** If the limits are numbers *and* $f$ is an $x$-part times a $y$-part, the double
integral is just two single integrals multiplied together:

$$\int_0^2\!\!\int_0^1 x\,y^2\,dy\,dx = \left(\int_0^2 x\,dx\right)\left(\int_0^1 y^2\,dy\right) = 2 \cdot \tfrac{1}{3} = \tfrac{2}{3}$$

This is because the inner integral is $x \cdot \frac{1}{3}$, and the constant $\frac{1}{3}$ comes straight out of the outer integral.

## 6. Example 2: a curved region (redraw the limits)

$$\int_0^1\!\!\int_{x^2}^{x} x\,y\,dy\,dx$$

**Step 1, reading the region:** $x$ runs from $0$ to $1$, and for each $x$, $y$ runs from the curve $y = x^2$ up to the
line $y = x$. They meet at $(0, 0)$ and $(1, 1)$.

![The region between y = x² and y = x. On the left, a vertical strip runs from the parabola up to the line. On the right, a horizontal strip runs from the line across to the parabola.](images/order-of-integration/parabola.svg)

**Original order (vertical strips):**

$$\int_{x^2}^{x} x\,y\,dy = x \cdot \frac{x^2 - x^4}{2} = \frac{x^3 - x^5}{2}, \qquad \int_0^1 \frac{x^3 - x^5}{2}\,dx = \frac{1}{2}\left(\frac{1}{4} - \frac{1}{6}\right) = \frac{1}{24}$$

**Swapped order (horizontal strips):**

- Outer: $y$ covers $0$ to $1$.
- Inner: a horizontal strip at height $y$ enters on the line $y = x$, so at $x = y$, and leaves on the parabola
  $y = x^2$, so at $x = \sqrt{y}$. Each edge has been solved for $x$.

$$\int_0^1\!\!\int_{y}^{\sqrt{y}} x\,y\,dx\,dy = \int_0^1 y \cdot \frac{y - y^2}{2}\,dy = \frac{1}{2}\left(\frac{1}{3} - \frac{1}{4}\right) = \frac{1}{24} \;✓$$

Note how the edges swapped roles. The line was the *top* of the vertical strips and is the *left* end of the
horizontal ones, because a horizontal line crosses it first.

## 7. Example 3: swapping to make it possible

$$\int_0^1\!\!\int_{x}^{1} \sin(y^2)\,dy\,dx$$

The inner integral is $\int \sin(y^2)\,dy$, which has **no formula** in ordinary functions. In this order you're stuck.

![The triangle above the line y = x. Vertical strips run from y = x up to 1; horizontal strips run from x = 0 across to x = y.](images/order-of-integration/rescue.svg)

**The region:** $x$ from $0$ to $1$, and $y$ from the line $y = x$ up to $1$. That's the triangle above the diagonal.

**Swap.** $y$ covers $0$ to $1$. A horizontal strip at height $y$ starts at the $y$-axis ($x = 0$) and stops at the
line ($x = y$):

$$\int_0^1\!\!\int_0^{y} \sin(y^2)\,dx\,dy$$

Now the inner variable is $x$, and $\sin(y^2)$ doesn't contain any $x$. **It's a constant**, so the inner integral is
just constant × length:

$$\int_0^{y} \sin(y^2)\,dx = y\,\sin(y^2)$$

The $y$ it produced is exactly the factor that [substitution](integration-techniques.md) needs ($u = y^2$,
$du = 2y\,dy$):

$$\int_0^1 y \sin(y^2)\,dy = \Bigl[-\tfrac{1}{2}\cos(y^2)\Bigr]_0^1 = \frac{1 - \cos 1}{2} \approx 0.2298$$

**How to spot this case:** the inner integral is impossible, and the function depends only on the *outer* variable.
Swapping makes it constant along the new strips. [multiple-integrals.md](multiple-integrals.md) does the same with
$e^{x^2}$.

## 8. Example 4: one order needs two integrals

$$\int_0^1\!\!\int_0^{x} x\,dy\,dx \;+\; \int_1^2\!\!\int_0^{2-x} x\,dy\,dx$$

Two integrals added together, over two pieces that share the edge $x = 1$. Together they make a tent-shaped
triangle with corners $(0, 0)$, $(1, 1)$ and $(2, 0)$.

![A tent-shaped triangle. Vertical strips need one top-edge formula on the left half and another on the right. Horizontal strips all run from the left side to the right side.](images/order-of-integration/tent.svg)

**Why two?** With vertical strips, the top edge is $y = x$ on the left half and $y = 2 - x$ on the right. One
integral can't switch formulas partway, so it splits:

$$\int_0^1 x \cdot x\,dx + \int_1^2 x(2 - x)\,dx = \frac{1}{3} + \frac{2}{3} = 1$$

**Swap, and it's one integral.** $y$ covers $0$ to $1$. Every horizontal strip enters on the left side ($x = y$) and
leaves on the right side ($x = 2 - y$). The formulas never change:

$$\int_0^1\!\!\int_{y}^{2-y} x\,dx\,dy = \int_0^1 \frac{(2-y)^2 - y^2}{2}\,dy = \int_0^1 (2 - 2y)\,dy = 1 \;✓$$

It works the other way round too. Swapping a single integral can force a split, if the new strips cross a corner
where the boundary changes formula. That's what step 5 of the recipe is for.

## 9. When swapping is allowed, and when it isn't

| Situation | Can you swap? |
|---|---|
| $f$ continuous on a closed, bounded region (rectangle, triangle, disc, …) | **yes**, always |
| $f \ge 0$ everywhere, even over an infinite region | **yes**: both orders agree, even if the answer is $\infty$ (Tonelli's theorem) |
| the total of $\lvert f \rvert$ is finite | **yes** (Fubini's theorem) |
| $f$ changes sign *and* the positive and negative parts are both infinite | **no**: the orders can disagree |

Every example above is in the first row. An infinite region is fine as long as nothing cancels. Here $f$ is never
negative, and both orders give $1$:

$$\int_0^\infty\!\!\int_0^\infty e^{-(x+y)}\,dy\,dx = \left(\int_0^\infty e^{-x}\,dx\right)\left(\int_0^\infty e^{-y}\,dy\right) = 1 \cdot 1 = 1$$

### The example that breaks it

$$f(x, y) = \frac{x^2 - y^2}{(x^2 + y^2)^2} \quad \text{on the square } 0 \le x \le 1, \; 0 \le y \le 1$$

![The square coloured by the sign of f: blue below the diagonal, red above, both growing without bound near the corner (0, 0).](images/order-of-integration/failure.svg)

The inner integral is fine on its own. You can check by differentiating that $\frac{y}{x^2 + y^2}$ has derivative $f$ with respect to $y$, so

$$\int_0^1 f\,dy = \left[\frac{y}{x^2 + y^2}\right]_{y=0}^{y=1} = \frac{1}{1 + x^2}, \qquad \int_0^1 \frac{dx}{1 + x^2} = \frac{\pi}{4}$$

Swapping $x$ and $y$ flips the sign of $f$, so the other order gives $-\frac{\pi}{4}$.

**What went wrong:** near the corner, $f$ is enormous, positive below the diagonal and negative above it. Each part
on its own is infinite. Integrating "$dy$ first" lets them cancel one way, and "$dx$ first" lets them cancel another
way, and $\infty - \infty$ has no single answer. It's the grid of section 3 with infinitely many huge entries of both
signs, and for sums like that, the order of adding really can change the total.

**In practice:** if $f$ is continuous on a closed, bounded region, or never negative, swap freely.

## 10. Three variables

Exactly the same rules apply, with six possible orders instead of two. Take the solid corner under the plane
$x + y + z = 1$. Each inner limit may only use variables further out:

$$\int_0^1\!\!\int_0^{1-x}\!\!\int_0^{1-x-y} 1\;dz\,dy\,dx \;=\; \int_0^1\!\!\int_0^{1-z}\!\!\int_0^{1-z-y} 1\;dx\,dy\,dz \;=\; \frac{1}{6}$$

To work out the new limits, use the same recipe one layer at a time. Picture the solid's "shadow" on the plane of the
two outer variables, find the 2D limits for that shadow, then find where the innermost strip enters and leaves the
solid.

## 11. Common mistakes

| Mistake | Fix |
|---|---|
| swapping $dy\,dx$ and leaving the limits as they were | each limit belongs to a variable; redraw them from the region |
| an inner variable in the final answer | the inner variable must be gone once the inner integral is done |
| a variable in the outer limits | outer limits are always numbers |
| inner limits using their own variable | inner limits may only use variables further out |
| treating the frozen variable as a variable: $\int x\,y\,dy = \frac{x^2 y^2}{4}$ | it's a constant: $\int x\,y\,dy = \frac{x\,y^2}{2}$ |
| swapping without a sketch | always sketch; the sketch is where the new limits come from |

## Summary

| Question | Answer |
|---|---|
| Can the inner integral be done on its own? | yes: freeze the outer variable and treat it as a constant |
| What comes out of it? | a function of the outer variable only (the area of one slice) |
| Can $dy\,dx$ become $dx\,dy$? | yes, for continuous $f$ on a bounded region, or any $f \ge 0$ |
| Do the limits just move across? | only for a rectangle; otherwise redraw them from a sketch |
| Why swap? | to make an impossible inner integral possible, or to turn two integrals into one |
| When does it fail? | when $f$ has infinite positive and negative parts that cancel |
