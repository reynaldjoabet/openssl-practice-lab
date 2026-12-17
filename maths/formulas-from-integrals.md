# Famous formulas you can derive with integrals

Most of the formulas from school geometry and physics ($\pi R^2$, $\tfrac43\pi R^3$, $\tfrac12 at^2$, $\tfrac12 mv^2$,
…) were handed to you as facts. Every one of them comes from the same idea as an integral (see
[integrals.md](integrals.md)): **cut the thing into thin pieces whose size you know, then add them up.**

The recipe is always the same:

1. **Choose the pieces.** Rings, strips, disks, bands or shells: whatever shape makes each piece easy to measure.
2. **Measure one piece.** Write its size as (something you know) × (its thickness), like $2\pi r \cdot dr$.
3. **Add them up.** Integrate over the whole range. The thickness shrinks to $0$, and so does the error in each
   piece.

| formula | what it measures | pieces | integral |
|---|---|---|---|
| $\pi R^2$ | area of a circle | rings | $\int_0^R 2\pi r\,dr$ |
| $\tfrac12 bh$ | area of a triangle | strips | $\int_0^h b\,(1 - \tfrac{y}{h})\,dy$ |
| $\pi ab$ | area of an ellipse | strips | $\int_{-a}^{a} 2b\sqrt{1 - x^2/a^2}\,dx$ |
| $\tfrac13 \pi R^2 h$ | volume of a cone | disks | $\int_0^h \pi \bigl(\tfrac{Rx}{h}\bigr)^2 dx$ |
| $\tfrac13 Bh$ | volume of a pyramid | square slices | $\int_0^h B \bigl(\tfrac{x}{h}\bigr)^2 dx$ |
| $\tfrac43 \pi R^3$ | volume of a sphere | disks | $\int_{-R}^{R} \pi (R^2 - x^2)\,dx$ |
| $4\pi R^2$ | surface of a sphere | bands | $\int_{-R}^{R} 2\pi R\,dz$ |
| $2\pi^2 R r^2$ | volume of a torus | shells | $\int 2\pi x \cdot 2\sqrt{r^2 - (x-R)^2}\,dx$ |
| $v_0 t + \tfrac12 a t^2$ | distance, steady acceleration | time steps | $\int_0^t (v_0 + a\tau)\,d\tau$ |
| $\tfrac12 k x^2$ | energy in a spring | stretch steps | $\int_0^x k s\,ds$ |
| $\tfrac12 m v^2$ | kinetic energy | speed steps | $\int_0^v m u\,du$ |
| $\sqrt{2GM/R}$ | escape velocity | distance steps | $\int_R^\infty \frac{GMm}{r^2}\,dr$ |
| $\tfrac12 CV^2$ | energy in a capacitor | charge steps | $\int_0^Q \frac{q}{C}\,dq$ |
| $\tfrac12 \rho g W H^2$ | force of water on a dam | depth strips | $\int_0^H \rho g y \cdot W\,dy$ |
| $V_0/\sqrt2$ | RMS voltage | time steps | $\frac{1}{2\pi}\int_0^{2\pi} \sin^2 t\,dt$ |

## 1. Area of a circle: rings

Slice the circle into thin **concentric rings**, like the rings of a tree. A ring at distance $r$ from the centre
has a circumference of $2\pi r$ and a tiny thickness $dr$. Cut it and unroll it: it becomes a thin strip, almost a
rectangle, of length $2\pi r$ and width $dr$. So its area is about

$$dA = 2\pi r\,dr$$

Add up the rings from the centre ($r = 0$) to the edge ($r = R$):

$$A = \int_0^R 2\pi r\,dr = 2\pi \Bigl[\frac{r^2}{2}\Bigr]_0^R = 2\pi \cdot \frac{R^2}{2} = \pi R^2$$

Watch the rings unroll. Each one stands up as a bar of height $2\pi r$ and width $dr$, at distance $r$ along the
axis. The bars grow in a straight line, so together they fill a **triangle** with base $R$ and height $2\pi R$:

![Animation: a circle of radius 1 cut into 8 rings. Each ring in turn is highlighted and unrolled into a bar of width dr and height 2 pi r, standing at distance r. The bars fill a triangle; with 32 thinner rings it is almost exact, and in the limit the triangle has base R and height 2 pi R, so its area is pi R squared.](images/formulas/rings-unroll.svg)

$$\text{triangle} = \frac12 \cdot \text{base} \cdot \text{height} = \frac12 \cdot R \cdot 2\pi R = \pi R^2$$

The triangle *is* the integral: the line $2\pi r$ is the integrand, and the area under it from $0$ to $R$ is
$\int_0^R 2\pi r\,dr$.

![Still version: the unrolled rings forming a triangle of base R and height 2 pi R.](images/formulas/rings-unroll-still.svg)

**Check it with numbers.** Take $R = 1$ and $n$ rings, each $dr = 1/n$ thick, using each ring's inner radius:

| rings $n$ | sum of $2\pi r\,dr$ |
|---|---|
| 4 | 2.356 |
| 8 | 2.749 |
| 32 | 3.043 |
| 100 | 3.110 |
| 1 000 | 3.1385 |
| $\to \infty$ | $\to \pi = 3.14159\ldots$ (exact) |

The sums are $\pi(1 - 1/n)$, which goes to $\pi$ as $n \to \infty$.

**Why "about"?** A ring is not exactly a rectangle: its outer edge is a little longer than its inner edge. Its
exact area is the big disk minus the small one:

$$\pi (r + dr)^2 - \pi r^2 = 2\pi r\,dr + \pi\,dr^2$$

The extra $\pi\,dr^2$ is the sliver we ignore. There are $R/dr$ rings, so all the slivers together come to about
$\pi R\,dr$, which goes to $0$ as $dr \to 0$. It is the same story as the sliver above each rectangle in
[integrals.md](integrals.md#why-freezing-the-height-is-allowed).

**Area and circumference are linked.** Read the other way, the rings say that the area grows by one ring,
$2\pi R\,dR$, when the radius grows by $dR$. So the derivative of the area is the circumference:

$$\frac{d}{dR}\bigl(\pi R^2\bigr) = 2\pi R$$

### The Cartesian way: vertical strips and $x = R\sin\theta$

The same area comes out if you cut the circle into ordinary vertical strips, as in
[integrals.md](integrals.md). It takes more steps, but it shows a key technique, **substitution**, and what
"$dx = R\cos\theta\,d\theta$" really means.

**Step 1: set up the strips.** The circle is $x^2 + y^2 = R^2$. At position $x$ it reaches up to
$y = \sqrt{R^2 - x^2}$ and down to $-\sqrt{R^2 - x^2}$, so a strip there is $2\sqrt{R^2 - x^2}$ tall and $dx$
wide:

$$A = \int_{-R}^{R} 2\sqrt{R^2 - x^2}\,dx$$

The square root has no antiderivative from the basic rules, so describe the position in a way that suits a
circle: by an **angle**.

**Step 2: name the position by an angle.** Let

$$x = R\sin\theta$$

where $\theta$ is the angle from the vertical to the point on the circle above $x$. That point is
$(R\sin\theta,\ R\cos\theta)$, so the strip's half-height is simply $R\cos\theta$. As $x$ runs from $-R$ to $R$,
$\theta$ runs from $-\pi/2$ to $\pi/2$.

**Step 3: how a step in $\theta$ turns into a step in $x$.** Think of $dx$ as a tiny step in $x$ and $d\theta$ as a
tiny step in angle. They are **not equal**, because $x$ doesn't change at the same speed as $\theta$. The
derivative gives the speed:

$$\frac{dx}{d\theta} = \frac{d}{d\theta}\bigl(R\sin\theta\bigr) = R\cos\theta$$

Multiply both sides by $d\theta$:

$$dx = R\cos\theta\,d\theta$$

$R\cos\theta$ is the **conversion rate** between the two steps: how many units of $x$ one radian of turning is
worth at that angle. It changes as you go round:

| angle $\theta$ | $\cos\theta$ | one small step $d\theta$ moves $x$ by |
|---|---|---|
| $0°$ (top) | $1$ | $R\,d\theta$: full speed |
| $30°$ | $0.866$ | $0.866\,R\,d\theta$ |
| $60°$ | $0.5$ | $0.5\,R\,d\theta$: half speed |
| $80°$ | $0.174$ | $0.174\,R\,d\theta$ |
| $90°$ (side) | $0$ | nothing: $x$ momentarily stops |

At the top of the circle the point is moving sideways, so all of its motion goes into $x$. At the sides it
is moving straight up or down, so $x$ hardly changes. You can see it below: equal steps in $\theta$ (purple dots)
land on the x-axis as ticks that are crowded near $\pm R$ and spread out near $0$.

![Animation: a semicircle of radius R with points at equal 15 degree steps of theta, measured from the vertical. Dropped onto the x-axis they give ticks crowded near plus and minus R and spread out near 0. One step at a time is highlighted: the arc R d theta in red and the x-step in green. A zoomed right triangle shows the arc as the hypotenuse R d theta and the x-step as the horizontal side R cos theta d theta, with the angle theta between them.](images/formulas/dx-dtheta.svg)

**The same thing as a picture.** One step $d\theta$ moves the point a distance $R\,d\theta$ along the circle (arc
length = radius × angle). Zoomed in, that bit of arc is a straight line, tilted at the angle $\theta$ to the
horizontal, because the circle's direction is always at right angles to the radius. Its horizontal shadow is
the hypotenuse times $\cos\theta$:

$$dx = (R\,d\theta)\cos\theta$$

That is the derivative again, read off a right triangle.

![Still version: the step from 15 to 30 degrees, with its zoomed triangle.](images/formulas/dx-dtheta-still.svg)

**Step 4: translate every part of the integral.**

| in $x$ | in $\theta$ | why |
|---|---|---|
| $x$ | $R\sin\theta$ | the substitution |
| $\sqrt{R^2 - x^2}$ | $\sqrt{R^2 - R^2\sin^2\theta} = R\cos\theta$ | $1 - \sin^2\theta = \cos^2\theta$, and $\cos\theta \ge 0$ for $\theta$ in $[-\pi/2, \pi/2]$ |
| $dx$ | $R\cos\theta\,d\theta$ | the derivative, step 3 |
| from $x = -R$ | from $\theta = -\pi/2$ | $R\sin(-\pi/2) = -R$ |
| to $x = R$ | to $\theta = \pi/2$ | $R\sin(\pi/2) = R$ |

**Step 5: put it together.**

$$A = \int_{-R}^{R} 2\sqrt{R^2 - x^2}\,dx = \int_{-\pi/2}^{\pi/2} 2\,\underbrace{R\cos\theta}_{\text{half-height}} \cdot \underbrace{R\cos\theta\,d\theta}_{dx} = 2R^2 \int_{-\pi/2}^{\pi/2} \cos^2\theta\,d\theta$$

One $R\cos\theta$ is the strip's height, the other is the conversion from $d\theta$ to $dx$.

**Step 6: integrate $\cos^2\theta$.** Use the double-angle identity $\cos 2\theta = 2\cos^2\theta - 1$, rearranged:

$$\cos^2\theta = \frac{1 + \cos 2\theta}{2}$$

$$\int_{-\pi/2}^{\pi/2} \cos^2\theta\,d\theta = \Bigl[\frac{\theta}{2} + \frac{\sin 2\theta}{4}\Bigr]_{-\pi/2}^{\pi/2} = \Bigl(\frac{\pi}{4} + 0\Bigr) - \Bigl(-\frac{\pi}{4} + 0\Bigr) = \frac{\pi}{2}$$

(This is the "average of $\cos^2$ is $\tfrac12$" from section 9: $\tfrac12$ over a length $\pi$.)

**Step 7: the answer.**

$$A = 2R^2 \cdot \frac{\pi}{2} = \pi R^2$$

The same as the rings. The substitution doesn't change the area, only how we walk across it: each
$x$-strip has exactly the same area as its matching $\theta$-strip, so the two running totals stay equal all the
way:

![Animation: left, a circle of radius 1 swept by a vertical strip from x = -1 to 1, its area filling in; right, the curve 2 cos squared theta from minus pi/2 to pi/2 swept by the matching theta = arcsin x. The two areas swept so far are equal at every step, and both reach pi.](images/formulas/circle-x-theta.svg)

![Still version: both sweeps at x = 0.2, theta = 12 degrees, area 1.968 each.](images/formulas/circle-x-theta-still.svg)

**Using symmetry: top half × 2, or top-right quarter × 4.** The circle is symmetric, so you can integrate only
part of it and multiply. All three set-ups use the same upper curve $y = \sqrt{R^2 - x^2}$; only the limits and
the multiplier change:

![Animation: three set-ups side by side. Whole circle: strips 2 root(R squared minus x squared) from minus R to R. Top half times 2: strips root(R squared minus x squared) from minus R to R, then the bottom half appears as a mirror copy. Top-right quarter times 4: the same strips from 0 to R, then copies 2, 3 and 4 fill the other quarters. Under each, the theta limits and the result pi R squared.](images/formulas/circle-symmetry.svg)

| set-up | integral in $x$ | $x$ limits → $\theta$ limits | in $\theta$ | result |
|---|---|---|---|---|
| whole circle | $\int_{-R}^{R} 2\sqrt{R^2 - x^2}\,dx$ | $-R \to R$ → $-\frac{\pi}{2} \to \frac{\pi}{2}$ | $2R^2 \int_{-\pi/2}^{\pi/2} \cos^2\theta\,d\theta$ | $2R^2 \cdot \frac{\pi}{2}$ |
| top half × 2 | $2\int_{-R}^{R} \sqrt{R^2 - x^2}\,dx$ | $-R \to R$ → $-\frac{\pi}{2} \to \frac{\pi}{2}$ | $2 \cdot R^2 \int_{-\pi/2}^{\pi/2} \cos^2\theta\,d\theta$ | $2 \cdot R^2 \cdot \frac{\pi}{2}$ |
| top-right quarter × 4 | $4\int_{0}^{R} \sqrt{R^2 - x^2}\,dx$ | $0 \to R$ → $0 \to \frac{\pi}{2}$ | $4 \cdot R^2 \int_{0}^{\pi/2} \cos^2\theta\,d\theta$ | $4 \cdot R^2 \cdot \frac{\pi}{4}$ |

All three give $\pi R^2$. The quarter is the most common in textbooks, because a lower limit of $0$ makes the
arithmetic easiest. Written out in full:

$$A = 4\int_0^R \sqrt{R^2 - x^2}\,dx \overset{x = R\sin\theta}{=} 4\int_0^{\pi/2} R\cos\theta \cdot R\cos\theta\,d\theta = 4R^2\Bigl[\frac{\theta}{2} + \frac{\sin 2\theta}{4}\Bigr]_0^{\pi/2} = 4R^2 \cdot \frac{\pi}{4} = \pi R^2$$

The new limits come from $x = R\sin\theta$: $x = 0$ gives $\theta = 0$, and $x = R$ gives $\theta = \pi/2$.

![Still version: all three set-ups completed, each equal to pi R squared.](images/formulas/circle-symmetry-still.svg)

**Rings or strips?** Same answer, very different effort. Rings match the shape of a circle, so each piece is
easy ($2\pi r\,dr$). Strips don't, so we had to bring the angle in through the back door. **Choosing the pieces
well is half the job.** The $r$ in polar coordinates' $dA = r\,dr\,d\theta$ is the same kind of conversion rate
as the $R\cos\theta$ here (see [multiple-integrals.md](multiple-integrals.md#4-round-regions-polar-coordinates)).

## 2. Area of a triangle and an ellipse: strips

![Left: a triangle of base b and height h cut into horizontal strips; the strip at height y has width b(1 - y/h). Right: an ellipse with semi-axes a and b inside a dashed circle of radius a; a vertical strip of the ellipse is b/a times the circle's strip at the same place.](images/formulas/flat-shapes.svg)

**Triangle.** Cut a triangle of base $b$ and height $h$ into horizontal strips. At height $y$ the triangle has
narrowed in proportion, so the strip is $b(1 - y/h)$ wide and $dy$ thick:

$$A = \int_0^h b\Bigl(1 - \frac{y}{h}\Bigr)dy = b\Bigl[y - \frac{y^2}{2h}\Bigr]_0^h = b\Bigl(h - \frac{h}{2}\Bigr) = \frac12 bh$$

**Ellipse.** The ellipse $\frac{x^2}{a^2} + \frac{y^2}{b^2} = 1$ is a circle of radius $a$ squashed vertically by
$b/a$. At position $x$ its strip is $2b\sqrt{1 - x^2/a^2} = \frac{b}{a} \cdot 2\sqrt{a^2 - x^2}$ tall: exactly
$\frac{b}{a}$ times the circle's strip. Every strip shrinks by the same factor, so the whole area does too:

$$A = \frac{b}{a} \int_{-a}^{a} 2\sqrt{a^2 - x^2}\,dx = \frac{b}{a} \cdot \pi a^2 = \pi ab$$

With $a = b = R$ it is a circle again, and $\pi ab = \pi R^2$.

## 3. Volume of a cone and a pyramid: disks

Lay a cone of radius $R$ and height $h$ on its side, with the apex at $x = 0$. Slice it into thin disks. The
radius grows steadily from $0$ at the apex to $R$ at the base, so at position $x$ it is $Rx/h$, and the disk
has area $\pi (Rx/h)^2$ and thickness $dx$:

$$V = \int_0^h \pi \Bigl(\frac{Rx}{h}\Bigr)^2 dx = \frac{\pi R^2}{h^2}\Bigl[\frac{x^3}{3}\Bigr]_0^h = \frac{\pi R^2}{h^2} \cdot \frac{h^3}{3} = \frac13 \pi R^2 h$$

Below, $R = 1$ and $h = 2$. The top shows the slice moving along the cone; the bottom graphs the slice area
$A(x)$, and the volume is the area under that graph:

![Animation: a cone of radius 1 and length 2 on its side, with the surrounding cylinder dashed. A red disk slides from the apex to the base, growing; below, the graph of slice area pi (x/2) squared fills in. The total is 2 pi / 3, one third of the cylinder's 2 pi.](images/formulas/cone-slices.svg)

**Where the ⅓ comes from.** The slice area grows like $x^2$, and $\int_0^h x^2\,dx = h^3/3$. A cylinder has
the same slice all the way along, so its graph is flat, and its volume is the full rectangle $\pi R^2 h$. The
cone's graph is a parabola that starts at $0$, and the area under a parabola is $\tfrac13$ of its rectangle.

![Still version: the cone with a disk halfway along, and the graph of slice areas.](images/formulas/cone-slices-still.svg)

**Any pyramid works the same way.** If the base has area $B$, a slice at distance $x$ from the apex is the same
shape scaled by $x/h$, so its area is $B(x/h)^2$:

$$V = \int_0^h B\Bigl(\frac{x}{h}\Bigr)^2 dx = \frac13 Bh$$

The shape of the base does not matter: square, triangle, circle (the cone) or anything else.

## 4. Volume of a sphere: disks

Slice a sphere of radius $R$ into disks along the $x$-axis. The slice at $x$ is a disk of radius
$\sqrt{R^2 - x^2}$ (Pythagoras), so its area is $\pi(R^2 - x^2)$:

$$V = \int_{-R}^{R} \pi (R^2 - x^2)\,dx = \pi \Bigl[R^2 x - \frac{x^3}{3}\Bigr]_{-R}^{R} = \pi\Bigl(2R^3 - \frac{2R^3}{3}\Bigr) = \frac43 \pi R^3$$

![Animation: a sphere of radius 1 with a red disk sliding from x = -1 to 1. The disk is small at the ends and largest in the middle. Below, the graph of slice area pi (1 - x squared), an upside-down parabola, fills in. The total is 4 pi / 3.](images/formulas/sphere-disks.svg)

![Still version: the sphere sliced at x = 0.5, with the graph filled up to there.](images/formulas/sphere-disks-still.svg)

**Archimedes' way of seeing it.** Split the slice area into two parts: $\pi(R^2 - x^2) = \pi R^2 - \pi x^2$.

- $\pi R^2$ is a slice of the **cylinder** of radius $R$ around the sphere.
- $\pi x^2$ is a slice of a **double cone** whose radius at $x$ is $|x|$.

So *sphere = cylinder − double cone*, slice by slice, and therefore in total:

$$\frac43 \pi R^3 = \underbrace{2\pi R^3}_{\text{cylinder}} - \underbrace{2 \cdot \tfrac13 \pi R^3}_{\text{two cones}}$$

Archimedes was so proud of the sphere-in-a-cylinder result (the sphere is $\tfrac23$ of the cylinder) that he
asked for it to be carved on his tomb.

**Another way: onion shells.** Build the ball from thin spherical shells, each with area $4\pi r^2$ (section 5)
and thickness $dr$:

$$V = \int_0^R 4\pi r^2\,dr = \frac43 \pi R^3$$

## 5. Surface area of a sphere: bands

Cut the sphere into horizontal **bands**, each $dz$ tall. A band at height $z$ goes around a circle of radius
$\rho = \sqrt{R^2 - z^2}$, so its length is $2\pi\rho$. But its width is *not* $dz$: the surface is tilted,
so going up by $dz$ means walking a slanted distance $R\,dz/\rho$ along the surface. Near the equator the band is
upright, so the width is close to $dz$. Near a pole it is nearly flat, so the width is much bigger than $dz$.

Multiply:

$$\text{band area} = 2\pi\rho \cdot \frac{R\,dz}{\rho} = 2\pi R\,dz$$

The $\rho$ cancels. **Every band of the same height has the same area**, wherever it is on the sphere. That
is also the area of the matching band on the cylinder that wraps the sphere:

![Animation: a sphere of radius 1 and the cylinder that wraps it, both cut into bands of height 0.2. A red band moves down the sphere and a purple band moves down the cylinder at the same height. Near the poles the sphere band is smaller around but slanted; near the equator it is bigger around but upright. Both always have area 2 pi times 0.2 = 1.257. The total is 4 pi R squared.](images/formulas/sphere-bands.svg)

$$A = \int_{-R}^{R} 2\pi R\,dz = 2\pi R \cdot 2R = 4\pi R^2$$

This is Archimedes' **hat-box theorem**: the sphere's surface has the same area as the side of the cylinder
around it, $2\pi R \cdot 2R$. One practical result: slice an orange into slices of equal thickness, and every
slice has the same amount of peel.

![Still version: a band on the sphere and the matching band on the cylinder.](images/formulas/sphere-bands-still.svg)

**Check: area is the derivative of volume.** Adding one thin shell of thickness $dR$ to a ball adds a volume of
about (surface area) × $dR$, so the surface area is the derivative of the volume:

$$\frac{d}{dR}\Bigl(\frac43 \pi R^3\Bigr) = 4\pi R^2$$

It is the same link as circle area and circumference in section 1, one dimension up.

**Where does the slant width come from?** Describe a point on the sphere by its latitude $\varphi$. Then
$z = R\sin\varphi$ and $\rho = R\cos\varphi$. Moving by $d\varphi$ walks $R\,d\varphi$ along the surface and raises
$z$ by $dz = R\cos\varphi\,d\varphi$. So the walk is $R\,d\varphi = dz/\cos\varphi = R\,dz/\rho$.

## 6. Volume of a torus (a doughnut): shells

A torus is made by spinning a disk of radius $r$ around an axis that is a distance $R$ from the disk's centre.
Cut the disk into thin vertical strips. A strip at distance $x$ from the axis is $2\sqrt{r^2 - (x - R)^2}$ tall, and
spinning it sweeps out a thin **cylindrical shell** of radius $x$. Unrolled, the shell is a thin slab:
$2\pi x$ long, as tall as the strip, and $dx$ thick.

![Cross-section of a torus: a disk of radius r whose centre is R from a vertical dashed axis, with its mirror image on the other side. A thin vertical strip of the disk at distance x from the axis sweeps out a cylindrical shell, shown as a dashed ellipse.](images/formulas/torus-shells.svg)

$$V = \int_{R - r}^{R + r} 2\pi x \cdot 2\sqrt{r^2 - (x - R)^2}\,dx$$

Put $u = x - R$, so $x = R + u$ and $u$ runs from $-r$ to $r$:

$$V = 2\pi R \underbrace{\int_{-r}^{r} 2\sqrt{r^2 - u^2}\,du}_{\text{area of the disk} = \pi r^2} + 2\pi \underbrace{\int_{-r}^{r} 2u\sqrt{r^2 - u^2}\,du}_{= 0 \text{ (odd function)}} = 2\pi R \cdot \pi r^2 = 2\pi^2 R r^2$$

The second integral is $0$ because the strips left of the centre are exactly balanced by those on the right.

**Reading the answer: Pappus's theorem.** $2\pi^2 R r^2 = (\pi r^2) \times (2\pi R)$: the **area of the disk** times
the **distance its centre travels** around the axis. That shortcut works for any flat shape spun around an axis
it does not cross.

For a doughnut with $R = 3$ cm and $r = 1$ cm: $V = 2\pi^2 \cdot 3 \cdot 1 \approx 59.2$ cm³. The same reasoning
for the surface (circumference $2\pi r$ times the distance $2\pi R$) gives $4\pi^2 R r \approx 118.4$ cm².

## 7. Physics: areas under a straight line

Many physics formulas with a $\tfrac12$ in them are the area of a triangle under a straight-line graph:

![Three graphs. Distance under steady acceleration: under the line v = v0 + at there is a rectangle v0 t and a triangle half a t squared. Spring work: under F = kx there is a triangle half k x squared. Capacitor energy: under V = q/C there is a triangle half Q V.](images/formulas/straight-lines.svg)

**Distance under steady acceleration.** The speed grows in a straight line, $v(\tau) = v_0 + a\tau$, and
distance is the area under speed (speed × a short time, added up):

$$s = \int_0^t (v_0 + a\tau)\,d\tau = \Bigl[v_0\tau + \frac12 a\tau^2\Bigr]_0^t = v_0 t + \frac12 a t^2$$

The rectangle $v_0 t$ is the distance you would cover at your starting speed. The triangle $\tfrac12 at^2$ is
the extra from speeding up. A ball dropped from rest falls $\tfrac12 \cdot 9.81 \cdot 2^2 \approx 19.6$ m in 2 s.

**Work to stretch a spring.** A spring pulls back with force $F = ks$ when stretched by $s$ (Hooke's law). The
force grows as you pull, so the work is the area under it, not force × distance:

$$W = \int_0^x k s\,ds = \frac12 k x^2$$

A spring with $k = 200$ N/m stretched by $0.1$ m stores $\tfrac12 \cdot 200 \cdot 0.01 = 1$ J.

**Energy in a capacitor.** Moving a small charge $dq$ onto a capacitor that is already at voltage $V = q/C$
costs $V\,dq$ of work:

$$E = \int_0^Q \frac{q}{C}\,dq = \frac{Q^2}{2C} = \frac12 QV = \frac12 CV^2$$

## 8. More physics: kinetic energy, escape velocity, a dam

**Kinetic energy.** Work is force times distance, added up: $W = \int F\,dx$. With $F = m\frac{dv}{dt}$ (Newton's
second law) and $dx = v\,dt$:

$$W = \int m\frac{dv}{dt}\,v\,dt = \int_0^v m u\,du = \frac12 m v^2$$

That is the work needed to bring a mass $m$ from rest to speed $v$: its **kinetic energy**. The same trick with
$F = ma$ and constant $a$ gives the other famous one: $\int_{v_0}^{v} u\,du = \int_0^s a\,dx$, so
$v^2 = v_0^2 + 2as$.

**Escape velocity.** Gravity pulls with $F = \frac{GMm}{r^2}$, weaker the further out you go. The work to climb
from the surface ($r = R$) all the way out to infinity is

$$W = \int_R^{\infty} \frac{GMm}{r^2}\,dr = GMm\Bigl[-\frac1r\Bigr]_R^{\infty} = GMm\Bigl(0 + \frac1R\Bigr) = \frac{GMm}{R}$$

It is finite, even though the distance is infinite, because the force fades fast. A rocket escapes if its
kinetic energy covers it: $\tfrac12 m v^2 = \frac{GMm}{R}$, so

$$v_{\text{escape}} = \sqrt{\frac{2GM}{R}}$$

For Earth ($G = 6.674 \times 10^{-11}$, $M = 5.972 \times 10^{24}$ kg, $R = 6.371 \times 10^{6}$ m) that is about
$11.2$ km/s.

**Force of water on a dam.** Water pressure grows with depth: at depth $y$ it is $\rho g y$. A horizontal strip of a
dam of width $W$ and height $dy$ feels a force of pressure × area $= \rho g y \cdot W\,dy$. Add the strips from
the surface to the bottom, depth $H$:

$$F = \int_0^H \rho g y\,W\,dy = \frac12 \rho g W H^2$$

A dam 20 m wide holding water 10 m deep feels $\tfrac12 \cdot 1000 \cdot 9.81 \cdot 20 \cdot 10^2 \approx 9.8$
million newtons. Because of the $H^2$, doubling the depth quadruples the force, which is why dams are thickest
at the bottom.

## 9. Averages: why mains voltage is "230 V"

The **average** of a function over $[a, b]$ is its integral divided by the length: the height of the rectangle
with the same area.

$$\text{average of } f = \frac{1}{b - a}\int_a^b f(t)\,dt$$

An important one is the average of $\sin^2 t$. Since $\sin^2 t + \cos^2 t = 1$ and the two are the same
shape shifted, each must average $\tfrac12$. The picture shows it: the humps above $\tfrac12$ exactly fill the
dips below.

![The curve sin squared t from 0 to 2 pi with a dashed line at one half. The red humps above the line have exactly the same shape as the blue dips below it.](images/formulas/sin-squared.svg)

$$\int_0^{2\pi} \sin^2 t\,dt = \pi, \qquad \text{average} = \frac{\pi}{2\pi} = \frac12$$

**RMS voltage.** Mains electricity is $V(t) = V_0 \sin t$. The power it delivers into a resistor goes like
$V^2$, so what matters is the average of $V^2$, which is $\tfrac12 V_0^2$. The steady voltage giving the same
power is the **root mean square**:

$$V_{\text{rms}} = \sqrt{\frac12 V_0^2} = \frac{V_0}{\sqrt2} \approx 0.707\,V_0$$

"230 V" mains is the RMS value. The voltage actually swings to a peak of $230\sqrt2 \approx 325$ V.

## 10. More formulas from integrals

A few more, covered in other notes:

- **The bell curve's $\sqrt{2\pi}$.** $\int_{-\infty}^{\infty} e^{-x^2}\,dx = \sqrt\pi$, the reason $\sqrt{2\pi}$ appears in
  the normal distribution. The trick is rings again, in 3D: see [gaussian-integral.md](gaussian-integral.md).
- **$\ln x$ is an area.** $\ln x = \int_1^x \frac{dt}{t}$. See [exponential-and-log.md](exponential-and-log.md).
- **Polar area $dA = r\,dr\,d\theta$.** The rings of section 1, also cut by angle. See
  [multiple-integrals.md](multiple-integrals.md#4-round-regions-polar-coordinates).
- **Fourier coefficients.** Each one is an integral that measures how much of one wave is in a signal. See
  [fourier.md](fourier.md).

## Summary

| step | what you do | circle example |
|---|---|---|
| 1. choose the pieces | match the shape | rings |
| 2. measure one piece | (known length or area) × (thickness) | $2\pi r \cdot dr$ |
| 3. add them up | integrate over the range | $\int_0^R 2\pi r\,dr$ |
| 4. compute | antiderivative, then subtract | $\pi R^2 - 0$ |

- **Pick pieces that fit the shape**: rings for circles, disks for solids of revolution, bands for curved
  surfaces, shells for things spun around an axis.
- **Size of a piece = a measurement you already know × its thickness.** The small error in each piece vanishes in
  the limit.
- **A ½ usually means a triangle** under a straight line ($\tfrac12 at^2$, $\tfrac12 kx^2$, $\tfrac12 mv^2$,
  $\tfrac12 CV^2$). **A ⅓ usually means a parabola** under $x^2$ (cones, pyramids).
- **Derivatives undo it**: area → circumference, volume → surface area.
