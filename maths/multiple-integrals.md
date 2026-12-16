# Double and triple integrals: adding up columns and boxes

A single integral adds up thin **rectangles** to get an area (see [integrals.md](integrals.md)). Add a dimension
and the idea stays the same. Only the little piece changes:

| Integral | Cut up | Little piece | Add up |
|---|---|---|---|
| $\int_a^b f(x)\,dx$ | a line | a step $dx$ | height × width |
| $\iint_R f(x,y)\,dA$ | a flat region $R$ | a tile $dA = dx\,dy$ | height × tile area |
| $\iiint_V f(x,y,z)\,dV$ | a solid $V$ | a box $dV = dx\,dy\,dz$ | value × box volume |

In every row the value (height, density) changes from piece to piece, and the size of the piece is the same for
all of them. For animations of which one changes, and why freezing the height inside one piece still gives the
exact answer, see [What changes and what stays fixed](integrals.md#what-changes-and-what-stays-fixed).

The main example is a dome-shaped roof, $f(x,y) = 4 - x^2 - y^2$. It is $4$ high in the middle and slopes away in
every direction.

## 1. Double integrals: columns instead of rectangles

Take the part of the roof above the unit square, $0 \le x \le 1$ and $0 \le y \le 1$. How much space is under it?

Cut the square into small tiles, stand a column on each one, and add up the columns:

$$\text{volume} \approx \sum_{i}\sum_{j} f(x_i, y_j)\,\Delta x\,\Delta y$$

![The solid under the dome built from 16 columns, from 100 columns, and as a smooth shape.](images/multiple-integrals/columns.svg)

| grid | columns | height from the highest corner | height from the middle |
|---|---:|---:|---:|
| 2 × 2 | 4 | 3.75000 | 3.37500 |
| 4 × 4 | 16 | 3.56250 | 3.34375 |
| 10 × 10 | 100 | 3.43000 | 3.33500 |
| 100 × 100 | 10 000 | 3.34330 | 3.33335 |

Both close in on $3.3333\ldots$, and that limit is the double integral:

$$\iint_R f(x,y)\,dA = \lim_{\text{tiles} \to 0} \sum_{i}\sum_{j} f(x_i, y_j)\,\Delta x\,\Delta y$$

As before, parts of the surface below the floor count as negative.

### What is a tile?

In a double integral, a **tile is a small rectangle on the floor**: the base of one column.

Looking down on the region from above:

```
  y
  ^
  +----+----+----+----+
  |    |    |    |    |
  +----+----+----+----+
  |    |####|    |    |   <- one tile: dx wide, dy deep
  +----+----+----+----+      area dA = dx * dy
  |    |    |    |    |
  +----+----+----+----+--> x
        <dx>
```

- **The tile** is a rectangle $dx$ wide and $dy$ deep. Its area is $dA = dx\,dy$.
- **The column** stands on that tile and goes up to the surface, so its height is $f(x, y)$.
- **The column's volume** is height × base area $= f(x, y)\,dA$.
- **Add up all the columns** and you get $\iint f(x, y)\,dA$, the volume under the surface.

Watch it tile by tile on the dome $4 - x^2 - y^2$ over the unit square, with a $4 \times 4$ grid. The green tile is
the same size every time; the red column on it changes height:

![Animation: a 4 by 4 grid of tiles on the unit square. One tile at a time lights up in green, seen from above and from the side, and a red column rises from it to the surface. Each tile has base area 0.0625; the height changes from tile to tile. The 16 column volumes add up to 3.34375, close to the exact 10/3.](images/multiple-integrals/tile-column.svg)

| | the size of a piece | what stands on it | the piece |
|---|---|---|---|
| $\int f(x)\,dx$ | a segment, length $dx$ | a height $f(x)$ | a thin rectangle (area) |
| $\iint f\,dA$ | a tile, area $dx\,dy$ | a height $f(x, y)$ | a column (volume) |
| $\iiint \rho\,dV$ | a box, volume $dx\,dy\,dz$ | a density $\rho$ | a small mass |

![Still version: all 16 columns standing on their tiles.](images/multiple-integrals/tile-column-still.svg)

**Does a tile have to be a rectangle?** No. Rectangles are just the natural shape when you cut along $x$ and $y$.
In polar coordinates you cut by radius and angle, so each tile is a curved slice of a ring with area
$r\,dr\,d\theta$ (section 4 explains where the $r$ comes from). Any shape works, as long as the tiles cover the
region without overlapping and all shrink to $0$.

Here is a disk of radius 1 tiled both ways, at three sizes:

![Animation: a disk of radius 1 tiled with squares on the left and with polar tiles on the right, at three sizes. Square tiles along the edge are cut by the circle (red), so the area is only bracketed, closing in on pi. Polar tiles fit the circle exactly; with the same dr and d theta, the outer highlighted tile is 3, 7 and then 15 times the inner one.](images/multiple-integrals/tile-shapes.svg)

| square tiles ($dx = dy$) | fully inside | cut by the edge | area between | polar tiles | outer tile ÷ inner tile |
|---|---|---|---|---|---|
| 0.5 | 4 | 12 | 1 and 4 | 2 rings × 8 slices | 3 |
| 0.25 | 32 | 28 | 2 and 3.75 | 4 rings × 16 slices | 7 |
| 0.125 | 164 | 60 | 2.56 and 3.5 | 8 rings × 32 slices | 15 |

- **Square tiles** don't fit a round edge. The ones the circle cuts through (red) stick out a little or miss a
  little. As the tiles shrink, that edge strip gets thinner and the area closes in on $\pi \approx 3.142$. The
  error goes to $0$, just like the sliver above each rectangle in one dimension.
- **Polar tiles** fit a circle exactly, which is why round regions are easier in polar coordinates. But they are
  not all the same size: with the same $dr$ and $d\theta$, a tile far from the centre is bigger than one near it.
  That growth is the extra $r$ in $dA = r\,dr\,d\theta$.

![Still version: the disk tiled with 0.25 squares and with 4 rings of 16 polar tiles.](images/multiple-integrals/tile-shapes-still.svg)

## 2. Working it out: one variable at a time

Nobody adds up columns by hand. Slice the solid like a loaf of bread instead.

![Left: the solid cut at one value of x, showing a red face of area A(x). Right: A(x) plotted against x.](images/multiple-integrals/slices.svg)

**Step 1: find the area of one slice.** Hold $x$ still, as if it were a plain number, and integrate over $y$:

$$A(x) = \int_0^1 (4 - x^2 - y^2)\,dy = \Bigl[4y - x^2 y - \tfrac{y^3}{3}\Bigr]_{y=0}^{y=1} = \tfrac{11}{3} - x^2$$

**Step 2: add up the slices.** Each has volume $A(x)\,dx$, so this is an ordinary single integral:

$$\int_0^1 \left(\tfrac{11}{3} - x^2\right)dx = \tfrac{11}{3} - \tfrac{1}{3} = \tfrac{10}{3} = 3.333\ldots$$

Written together, and worked from the **inside out**:

$$\int_0^1\!\!\int_0^1 (4 - x^2 - y^2)\,dy\,dx = \int_0^1 \left(\int_0^1 (4 - x^2 - y^2)\,dy\right)dx$$

The inner $dy$ goes with the inner integral sign, and the outer $dx$ with the outer one.

**Slicing the other way gives the same volume.** The loaf doesn't care which way you cut it. This is **Fubini's
theorem**, and it holds for any continuous function on a rectangle. Section 8 shows what can go wrong
without conditions.

For why this works, how to rewrite the limits, and four worked cases, see
[order-of-integration.md](order-of-integration.md).

## 3. Regions that aren't rectangles

Now the limits have to describe the shape. Take the triangle between $y = 0$, $y = x$ and $x = 1$:

![The same triangle cut into vertical strips, and into horizontal strips.](images/multiple-integrals/order.svg)

- **Vertical strips:** pick an $x$ from $0$ to $1$. The strip at that $x$ runs from $y = 0$ up to $y = x$.
- **Horizontal strips:** pick a $y$ from $0$ to $1$. The strip at that $y$ runs from $x = y$ across to $x = 1$.

$$\iint_R f\,dA = \int_0^1\!\!\int_0^x f\,dy\,dx = \int_0^1\!\!\int_y^1 f\,dx\,dy$$

**Two rules for limits:**

1. The **outer** limits are always plain numbers.
2. The **inner** limits may use the outer variable, never the inner one.

If your answer still has an $x$ or $y$ in it, one of these has been broken.

### Swapping the order can save you

$$\int_0^1\!\!\int_y^1 e^{x^2}\,dx\,dy$$

The inner integral, $\int e^{x^2}\,dx$, has no formula, so it looks hopeless. But it's the triangle above, cut into
horizontal strips. Cut it into vertical strips instead:

$$\int_0^1\!\!\int_0^x e^{x^2}\,dy\,dx = \int_0^1 x\,e^{x^2}\,dx = \Bigl[\tfrac{1}{2}e^{x^2}\Bigr]_0^1 = \frac{e - 1}{2} \approx 0.859$$

Integrating over $y$ first produced exactly the factor $x$ that [substitution](integration-techniques.md) needed.

**You can't just swap the integral signs.** Sketch the region and read the new limits off the picture.

## 4. Round regions: polar coordinates

Now take the **whole** dome, down to where it meets the floor. That happens when $x^2 + y^2 = 4$, a circle of radius
$2$. In $x$ and $y$ the limits are ugly: $y$ from $-\sqrt{4 - x^2}$ to $\sqrt{4 - x^2}$.

Circles are simple if you describe points by distance $r$ and angle $\theta$, using $x^2 + y^2 = r^2$. The dome is just
$4 - r^2$, and the limits are plain numbers. But what is the area of one tile?

![A polar grid, whose patches get wider away from the centre. Close up, one patch has sides dr and r dθ.](images/multiple-integrals/polar.svg)

**It is not $dr\,d\theta$.** The two red patches on the left have the same $dr$ and the same $d\theta$, yet the outer one is
clearly bigger. An angle isn't a length. Turning by $d\theta$ at distance $r$ moves you along an arc of length
$r\,d\theta$, so:

$$dA = (dr)(r\,d\theta) = r\,dr\,d\theta$$

With that, the volume is quick:

$$\int_0^{2\pi}\!\!\int_0^2 (4 - r^2)\,r\,dr\,d\theta = 2\pi\Bigl[2r^2 - \tfrac{r^4}{4}\Bigr]_0^2 = 2\pi(8 - 4) = 8\pi \approx 25.13$$

Leaving out the $r$ is the classic mistake. Here it would give $33.5$ instead of $25.1$.

The same extra $r$ solves the bell curve: see section 9 of
[probability-distributions.md](probability-distributions.md).

## 5. Triple integrals: boxes instead of columns

With three variables, we fill a solid with tiny boxes:

![A cube divided into small boxes. One box has sides dx, dy and dz.](images/multiple-integrals/boxes.svg)

All three dimensions are used up by the box itself, so there's no room left to draw $f$ as a height. Don't try to
picture a four-dimensional shape. Think of $f$ as a **density**, how much stuff there is per unit of volume at each
point:

$$\iiint_V \underbrace{f(x,y,z)}_{\text{kg per m}^3}\;\underbrace{dV}_{\text{m}^3} = \text{total mass in kg}$$

Setting $f = 1$ just adds up the boxes, which gives the volume: $\iiint_V 1\,dV$.

### Example: mass of a cube

A cube with sides of 1 m has density $x + y + z$ kg/m³, so it is lightest in one corner and heaviest in the
opposite one. Work from the inside out, as before:

$$\int_0^1\!\!\int_0^1\!\!\int_0^1 (x + y + z)\,dz\,dy\,dx = \int_0^1\!\!\int_0^1 \left(x + y + \tfrac{1}{2}\right)dy\,dx = \int_0^1 (x + 1)\,dx = \tfrac{3}{2}\text{ kg}$$

That makes sense: $x$, $y$ and $z$ each average $\frac{1}{2}$, so the average density is $\frac{3}{2}$.

### Example: limits for a solid with sloping sides

Take the corner cut off by the plane $x + y + z = 1$. Fix the variables one at a time, from the outside in:

1. $x$ can be anything from $0$ to $1$
2. once $x$ is fixed, $y$ goes from $0$ to $1 - x$
3. once both are fixed, $z$ goes from $0$ to $1 - x - y$

$$\int_0^1\!\!\int_0^{1-x}\!\!\int_0^{1-x-y} 1\,dz\,dy\,dx = \int_0^1 \frac{(1-x)^2}{2}\,dx = \frac{1}{6}$$

The same rule as in section 3 applies: each limit may only use variables further **out**.

## 6. Cylinders and spheres

Match the coordinates to the shape. Each set has its own little box:

| Coordinates | Good for | $dV$ |
|---|---|---|
| Cartesian $(x, y, z)$ | boxes, flat sides | $dx\,dy\,dz$ |
| cylindrical $(r, \theta, z)$ | pipes, cones, anything round about an axis | $r\,dr\,d\theta\,dz$ |
| spherical $(\rho, \varphi, \theta)$ | balls, anything round about a point | $\rho^2 \sin\varphi\,d\rho\,d\varphi\,d\theta$ |

Cylindrical is polar with a height added. For spherical, $\rho$ is the distance from the centre, $\varphi$ the angle down
from the pole, and $\theta$ the angle around the axis.

![Side view of a sphere. A point at distance ρ and angle φ is ρ sin φ away from the axis.](images/multiple-integrals/spherical.svg)

The factor $\rho^2 \sin\varphi$ comes from multiplying the three sides. The $\sin\varphi$ is there because circling the axis near a
pole is a much shorter trip than circling it at the equator, just like lines of latitude on a globe.

**Volume of a ball of radius $R$:**

$$\int_0^{2\pi}\!\!\int_0^{\pi}\!\!\int_0^R \rho^2 \sin\varphi\,d\rho\,d\varphi\,d\theta = \underbrace{\frac{R^3}{3}}_{\rho} \cdot \underbrace{2}_{\varphi} \cdot \underbrace{2\pi}_{\theta} = \frac{4}{3}\pi R^3$$

Note that $\varphi$ only goes to $\pi$, not $2\pi$. Otherwise you would count the ball twice.

(Books disagree on the names. Physics texts often swap $\theta$ and $\varphi$.)

## 7. What they are used for

| To find | Integrate |
|---|---|
| area of a region | $\iint_R 1\,dA$ |
| volume of a solid | $\iiint_V 1\,dV$ |
| mass | density |
| average value of $f$ | $\frac{1}{\text{area}} \iint_R f\,dA$ |
| centre of mass | $\bar{x} = \frac{1}{\text{mass}} \iiint_V x \cdot \text{density}\,dV$ |
| probability with two random quantities | their joint density over the region |

## 8. Going further

**One rule behind every conversion: the Jacobian.** The factors $r$ and $\rho^2\sin\varphi$ are the same kind of thing as the
$2x$ in $du = 2x\,dx$: an exchange rate between two ways of measuring size. In general, if $x$ and $y$ depend on new
variables $u$ and $v$,

$$dx\,dy = \left|\det\begin{pmatrix} \dfrac{\partial x}{\partial u} & \dfrac{\partial x}{\partial v} \\[3mm] \dfrac{\partial y}{\partial u} & \dfrac{\partial y}{\partial v} \end{pmatrix}\right| du\,dv$$

A small $du \times dv$ tile becomes a small slanted tile (a parallelogram) in $x$ and $y$, and the determinant is how
many times larger its area is. Check it with $x = r\cos\theta$, $y = r\sin\theta$:

$$\det\begin{pmatrix} \cos\theta & -r\sin\theta \\ \sin\theta & r\cos\theta \end{pmatrix} = r\cos^2\theta + r\sin^2\theta = r$$

**When the order does matter.** Fubini needs the total of $|f|$ to be finite. This function blows up at the corner
$(0, 0)$, and the two orders disagree:

$$\int_0^1\!\!\int_0^1 \frac{x^2 - y^2}{(x^2 + y^2)^2}\,dy\,dx = \frac{\pi}{4}, \qquad \int_0^1\!\!\int_0^1 \frac{x^2 - y^2}{(x^2 + y^2)^2}\,dx\,dy = -\frac{\pi}{4}$$

It has an infinite amount of positive volume and an infinite amount of negative volume. The answer depends on the
order in which you let them cancel. If $f$ is never negative, this can't happen, and you may always swap.

**Many dimensions.** Nothing stops at three, but grids do. With 100 points along each side, one dimension needs
$100$ points, three need a million, and ten need $10^{20}$. The way out is the **Monte Carlo** method: pick random
points and average $f$ over them. Its error shrinks like $\frac{1}{\sqrt{n}}$ *whatever the number of dimensions*.

For example, scatter points in a square and count how many land inside the quarter circle. Four times that fraction
estimates $\pi$. One run gave:

| random points | estimate of π |
|---:|---:|
| 100 | 3.2000 |
| 10 000 | 3.1396 |
| 1 000 000 | 3.1412 |

This is a slow method in one dimension, but one of the few that still work in fifty. Graphics, finance and physics simulations rely on it.

## Summary

| Idea | In short |
|---|---|
| Double integral | add up columns over a region: volume |
| Triple integral | add up boxes through a solid: mass, or volume if $f = 1$ |
| How to calculate | from the inside out, treating the other variables as constants |
| Limits | outer ones are numbers, inner ones may use variables further out |
| Swapping the order | same answer (for well-behaved $f$), but sketch the region first |
| Polar | $dA = r\,dr\,d\theta$: don't forget the $r$ |
| Spherical | $dV = \rho^2\sin\varphi\,d\rho\,d\varphi\,d\theta$ |
