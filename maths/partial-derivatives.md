# Partial derivatives and gradients: slope with more than one variable

On a curve, "how steep is it here?" has one answer (see [derivatives.md](derivatives.md)). On a hillside it
doesn't. Standing in one spot, the ground may rise steeply to the north, fall gently to the east, and be level in
some direction in between.

So for a function of two variables we ask two questions:

1. How steep is it if I move along **one axis only**? That's a *partial derivative*.
2. How do I combine those to get the slope in **any** direction, and find the steepest one? That's the *gradient*.

The main example is the dome from [multiple-integrals.md](multiple-integrals.md), $f(x, y) = 4 - x^2 - y^2$, at the
point $x = 0.25$, $y = 0.75$.

## 1. Partial derivatives: move one variable, freeze the rest

Cut straight through the dome, keeping $y$ fixed. The cut edge is an ordinary curve in $x$, and it has an ordinary
slope. Then do the same with $x$ fixed.

![Two cuts through the same point on the dome. Along x the slope is −0.5, and along y it is −1.5.](images/partial-derivatives/two-cuts.svg)

$$\frac{\partial f}{\partial x} = \lim_{h \to 0}\frac{f(x + h,\, y) - f(x, y)}{h}, \qquad \frac{\partial f}{\partial y} = \lim_{h \to 0}\frac{f(x,\, y + h) - f(x, y)}{h}$$

The curly $\partial$ is a warning: *there are other variables, and they're being held still.* Otherwise it means
the same as $d$. You'll also see the short form $f_x$ and $f_y$.

**There are no new rules to learn.** Treat the other variables as plain numbers and differentiate as usual:

$$f = 4 - x^2 - y^2 \quad\Rightarrow\quad \frac{\partial f}{\partial x} = -2x, \qquad \frac{\partial f}{\partial y} = -2y$$

For $\partial f / \partial x$, both $4$ and $y^2$ are constants, so they disappear. At our point:

$$\frac{\partial f}{\partial x} = -2(0.25) = -0.5, \qquad \frac{\partial f}{\partial y} = -2(0.75) = -1.5$$

Another example, where the frozen variable survives as a multiplier:

$$g = x^2 y + \sin y \quad\Rightarrow\quad \frac{\partial g}{\partial x} = 2xy, \qquad \frac{\partial g}{\partial y} = x^2 + \cos y$$

## 2. The gradient: both slopes in one arrow

Put the partial derivatives together as a vector. The symbol $\nabla$ is called "del" or "nabla":

$$\nabla f = \left(\frac{\partial f}{\partial x},\; \frac{\partial f}{\partial y}\right)$$

For the dome, $\nabla f = (-2x, -2y)$, and at our point it is $(-0.5, -1.5)$.

This arrow lies flat on the **map**, not on the hill. It tells you which way to walk:

- its **direction** is the steepest way up
- its **length** is how steep that is

![Left: contour map of the dome with arrows pointing to the top, longer where it is steeper. Right: the gradient is at right angles to the contour.](images/partial-derivatives/gradient.svg)

Every arrow points to the top of the dome. They are longest near the edge, where the dome is steepest, and shrink
to nothing at the top, where it is flat.

## 3. Slope in any direction

Choose a direction as an arrow of length 1, $\mathbf{u} = (u_1, u_2)$. Walk one small step $h$ that way. You move
$h u_1$ along $x$ and $h u_2$ along $y$, and each part changes the height at its own rate:

$$\Delta f \approx \frac{\partial f}{\partial x}\,h u_1 + \frac{\partial f}{\partial y}\,h u_2$$

Divide by $h$ and you have the **directional derivative**. It's a dot product:

$$D_{\mathbf{u}} f = \nabla f \cdot \mathbf{u}$$

**Example.** Go north-east from our point, $\mathbf{u} = \left(\tfrac{1}{\sqrt 2}, \tfrac{1}{\sqrt 2}\right)$:

$$(-0.5)\tfrac{1}{\sqrt 2} + (-1.5)\tfrac{1}{\sqrt 2} = -\sqrt{2} \approx -1.41$$

So two numbers are enough to know the slope in *every* direction. Here they all are, for our point:

![Slope against compass direction: a cosine wave with one steepest way up, one steepest way down, and two level directions.](images/partial-derivatives/directions.svg)

### Why the gradient is the steepest way

A dot product can be written with the angle $\alpha$ between the two arrows:

$$\nabla f \cdot \mathbf{u} = |\nabla f|\cos\alpha$$

Only $\alpha$ is ours to choose, so all three facts follow:

| Direction | $\cos\alpha$ | Slope | At our point |
|---|:---:|:---:|:---:|
| along $\nabla f$ | $1$ | $\lvert\nabla f\rvert$, steepest up | $\sqrt{0.5^2 + 1.5^2} = 1.58$ |
| opposite to $\nabla f$ | $-1$ | $-\lvert\nabla f\rvert$, steepest down | $-1.58$ |
| at right angles to it | $0$ | level | $0$ |

The last row explains the right angle in the picture. Walking along a contour keeps your height the same, so its
slope is $0$, so it has to be perpendicular to $\nabla f$. **On a map, the steepest path crosses every contour at a
right angle**, and where contours are packed closely, the gradient is long.

## 4. Approximating: the tangent plane

Up close, a smooth curve looks like a straight line. Up close, a smooth surface looks like a flat plane:

$$f(x + \Delta x,\, y + \Delta y) \approx f(x, y) + \frac{\partial f}{\partial x}\Delta x + \frac{\partial f}{\partial y}\Delta y$$

At our point the height is $3.375$. Move by $(0.02, 0.03)$:

$$3.375 + (-0.5)(0.02) + (-1.5)(0.03) = 3.3200 \qquad (\text{true value } 3.3187)$$

**The chain rule** falls straight out of this. If $x$ and $y$ both depend on time $t$, add up the two effects:

$$\frac{df}{dt} = \frac{\partial f}{\partial x}\frac{dx}{dt} + \frac{\partial f}{\partial y}\frac{dy}{dt}$$

One term for each route by which $t$ can affect $f$.

## 5. Peaks, bowls and saddles

At the top of a hill or the bottom of a bowl, it's flat in every direction, so $\nabla f = (0, 0)$. Setting **both**
partials to zero finds the candidates. But there is a third possibility that curves don't have:

![A peak, a bowl and a saddle, each with its flat point marked.](images/partial-derivatives/flat-points.svg)

A **saddle** is flat in the middle, yet goes up one way and down another, like a mountain pass. The simplest
example is $x^2 - y^2$ at $(0, 0)$.

To tell them apart, look at the second derivatives. There are four, arranged in a table called the **Hessian**:

$$H = \begin{pmatrix} f_{xx} & f_{xy} \\ f_{yx} & f_{yy} \end{pmatrix}, \qquad D = f_{xx}f_{yy} - f_{xy}^2$$

$f_{xy}$ means "differentiate by $x$, then by $y$". For any reasonably smooth function the order doesn't matter,
so $f_{xy} = f_{yx}$.

| Test at a flat point | Result | Example at $(0,0)$ | $D$ |
|---|---|---|:---:|
| $D > 0$ and $f_{xx} < 0$ | peak | $4 - x^2 - y^2$ | $4$ |
| $D > 0$ and $f_{xx} > 0$ | bowl | $x^2 + y^2$ | $4$ |
| $D < 0$ | saddle | $x^2 - y^2$ | $-4$ |
| $D = 0$ | the test can't tell | $x^4 + y^4$ | $0$ |

Checking only $f_{xx}$ and $f_{yy}$ is a trap. For $f = x^2 + 3xy + y^2$ both are $2$, so it curves upwards along each
axis. But $D = 4 - 9 = -5$: it's a saddle that goes down along the diagonal $y = -x$.

## 6. Gradient descent: walking downhill

Many problems come down to "find the inputs that make this as small as possible". Solving $\nabla f = 0$ exactly is
often hopeless, so walk there instead. The steepest way down is $-\nabla f$, so keep stepping that way:

$$(x, y) \;\leftarrow\; (x, y) - \eta\,\nabla f(x, y)$$

$\eta$ (eta) is the **learning rate**, which sets the size of the steps. On the oval bowl $f = x^2 + 4y^2$, starting
from $(-2.6,\, 1)$:

![Twelve steps on an oval bowl. A tiny rate barely moves, a good rate arrives, and a large rate bounces away.](images/partial-derivatives/descent.svg)

Height after a number of steps (the bottom is $0$):

| steps | rate 0.02 | rate 0.2 | rate 0.26 |
|---:|---:|---:|---:|
| 0 | 10.76 | 10.76 | 10.76 |
| 1 | 9.05 | 3.87 | 6.22 |
| 5 | 5.19 | 0.065 | 8.64 |
| 12 | 2.60 | 0.000051 | 25.4 |
| 50 | 0.11 | ≈ 0 | 8799 |

**Why the zigzag?** The gradient points *straight downhill from here*, which isn't the same as *towards the bottom*.
In an oval valley the sides are steeper than the floor, so you keep crossing from side to side.

**Why does it blow up?** Here each step multiplies $y$ by $(1 - 8\eta)$. At $\eta = 0.26$ that is $-1.08$: the point
jumps across the valley and lands slightly higher up the other side, every time.

### This is how machine learning works

Fit a line $y = mx + c$ to the points $(1, 2)$, $(2, 3)$ and $(3, 5)$. Measure how wrong the line is by its average
squared miss, called the **loss**:

$$L(m, c) = \frac{1}{3}\sum_{i=1}^{3} (m x_i + c - y_i)^2$$

The data is fixed. The variables are now $m$ and $c$, so $L$ is a landscape over the $(m, c)$ plane, shaped like a
bowl. Its gradient comes from the chain rule:

$$\frac{\partial L}{\partial m} = \frac{2}{3}\sum (m x_i + c - y_i)\,x_i, \qquad \frac{\partial L}{\partial c} = \frac{2}{3}\sum (m x_i + c - y_i)$$

Start with $m = c = 0$ and walk downhill at a rate of $0.1$:

| steps | m | c | loss |
|---:|---:|---:|---:|
| 0 | 0 | 0 | 12.6667 |
| 1 | 1.5333 | 0.6667 | 0.2163 |
| 10 | 1.4056 | 0.5478 | 0.0622 |
| 100 | 1.4894 | 0.3573 | 0.0556 |
| 1000 | 1.5000 | 0.3333 | 0.0556 |

It settles on $y = 1.5x + 0.333$, which is the best possible line.

Training a neural network follows the same recipe with millions or billions of variables in place of two. Working
out that many partial derivatives one by one would be far too slow. **Backpropagation** is the chain rule, organised
so that one backward pass gives all of them at once.

## 7. Going further

**The best point under a constraint.** Suppose you must stay on a path $g(x, y) = c$ and want the highest point on it.
Where the path crosses contours of $f$, you can still climb by walking along it. At the best point the path only
*touches* a contour, so the two are parallel there, and so are their gradients:

$$\nabla f = \lambda \nabla g$$

This is the method of **Lagrange multipliers**. For example, which rectangle with a perimeter of $20$ has the largest
area? Maximise $xy$ subject to $x + y = 10$. The gradients are $(y, x)$ and $(1, 1)$, so $y = \lambda = x$, which gives a
$5 \times 5$ square.

**Having both partials isn't enough.** Partial derivatives only check two directions. Take

$$f(x, y) = \frac{xy}{x^2 + y^2}, \qquad f(0, 0) = 0$$

It's $0$ along both axes, so both partials at the origin are $0$. But along the diagonal $y = x$ it equals
$\frac{1}{2}$ however close you get, so it isn't even continuous there. A proper gradient needs the surface to look
flat from *every* direction. It's enough for the partials to exist near the point and be continuous there.

**The fundamental theorem, again.** Walk along any path from $A$ to $B$ and add up the slope of each little step, and
you get the total climb:

$$\int_A^B \nabla f \cdot d\mathbf{r} = f(B) - f(A)$$

The route makes no difference, only the ends. With one variable this is exactly $\int_a^b f'(x)\,dx = f(b) - f(a)$ from
[integrals.md](integrals.md). In physics, it's why lifting a box takes the same energy against gravity whichever way
you carry it up.

## Summary

| Idea | In short |
|---|---|
| Partial derivative $\frac{\partial f}{\partial x}$ | slope along one axis, with the other variables frozen |
| Gradient $\nabla f$ | all the partials in one arrow |
| Its direction | the steepest way up, at right angles to the contours |
| Its length | how steep that is |
| Slope in direction $\mathbf{u}$ | $\nabla f \cdot \mathbf{u}$ |
| Flat points | $\nabla f = 0$: a peak, a bowl or a saddle |
| Gradient descent | keep stepping along $-\nabla f$ to find a low point |
