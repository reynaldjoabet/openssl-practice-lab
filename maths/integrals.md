# Integrals: adding up infinitely many thin rectangles

We have a curve $f(x)$ and want the area underneath it between $x = a$ and $x = b$.

There is a formula for the area of a rectangle, but none for a shape with a curved edge. So we cut the
shape into thin rectangles, add up their areas, and then make the rectangles thinner and thinner. The
integral is the number those sums close in on.

$$\int_a^b f(x)\,dx \;=\; \lim_{n\to\infty} \sum_{i=1}^{n} f(x_i)\,\Delta x$$

The rest of these notes build that line up one piece at a time, using one example throughout: the area
under $f(x) = x^2$ from $0$ to $3$. The exact answer turns out to be $9$.

## The big picture: chop, multiply, add

Area is the easiest case to draw, but it is only one case. Every integral does the same three things:

1. **Chop** the thing you're measuring into small pieces.
2. **Multiply** for each piece: *value × size of the piece*.
3. **Add** all the pieces up.

Then make the pieces smaller and smaller, and the sum settles on the exact answer. Here are three integrals doing
exactly that, side by side:

![Animation of three integrals side by side: area under a curve, volume under a roof, and distance from speed. Each is chopped into pieces, the pieces rise to their value, each piece is added into a bar at the bottom one at a time, then the pieces shrink and the bar settles on the exact value, marked in black.](images/integrals/chop-multiply-add.svg)

| | Area under a curve | Volume under a roof | Distance from speed |
|---|---|---|---|
| chop into | thin widths $dx$ | small floor tiles $dA$ | short times $dt$ |
| value × size | height × width | height × tile area | speed × time |
| each piece is | a thin rectangle (area) | a column (volume) | a short distance |
| coarse sum | 11.375 | 3.630 | 10.75 m |
| thinner pieces | 9.455 | 3.430 | 10.67 m |
| exact | $9$ | $\frac{10}{3}$ | $\frac{32}{3} \approx 10.67$ m |

The integral sign is the same in all three. Only the meaning of "value" and "size" changes. The pieces are areas
only when the value is a height and the size is a width.

![The same three integrals as a still picture: the pieces at full height and the bars filled.](images/integrals/chop-multiply-add-still.svg)

Two details will matter later. The integral is the **limit** of these sums, which is why it can be exact
(section 4). And values below zero count as negative (section 7).

## What changes and what stays fixed

Every piece has two numbers, and they behave differently:

```
    f(x)  ×  dx
     |        |
     |        +--  SIZE: the same for every piece. It shrinks only when we chop finer.
     |
     +-----------  VALUE: one number per piece. It changes from piece to piece.
```

Watch a highlighted piece walk across five different integrals. The **red** readout (the value) changes at
every step. The **green** readout (the size) never does:

![Animation of five integrals: area under x squared, volume under a roof, mass of a layer with changing density, distance from speed, and probability from a bell curve. A red piece steps across each one. The red value readout (height, density, speed) changes at every step; the green size readout (width, tile area, box volume, time step) stays the same.](images/integrals/what-changes.svg)

| | value (height, density, speed) | size ($dx$, $dA$, $dV$, $dt$) |
|---|---|---|
| from one piece to the next | **changes**: it follows the curve | **same** for every piece |
| inside one piece | **frozen**: one number, measured at one point | the width of that piece |
| as we chop finer | still follows the curve | **shrinks** toward 0 |
| example: $x^2$ on $[0, 3]$, 8 pieces | 0.04, 0.32, 0.88, … , 7.91 | 0.375 every time |
| example: bell curve on $[-3, 3]$ | 0.399 at the centre, 0.004 at $x = 3$ | 0.75 every time |

![Still version: the fifth piece highlighted in each of the five integrals, with its value and size.](images/integrals/what-changes-still.svg)

### dx is a width, not a rate

The "d" means "a tiny change in". On its own and as a ratio, it means two different things:

- **$dx$** is a tiny change in $x$: how far you step along the axis. It is a **width**, a length on the x-axis.
- **$\frac{dy}{dx}$** is a **rate of change**: how much $y$ changes per step in $x$. That is the derivative, a
  ratio of two tiny changes (see [derivatives.md](derivatives.md)).

In $\int f(x)\,dx$, the rate, if there is one, is $f(x)$, and $dx$ is the step. For distance from speed:

| | in $\int v(t)\,dt$ | what it is |
|---|---|---|
| $v(t)$ | speed, in m/s | the **rate**: how fast the distance changes |
| $dt$ | a short time, in s | the **step**: how long each piece lasts |
| $v(t)\,dt$ | m/s × s = m | the distance covered in that piece |

With equal pieces, $dx$ is the length of the interval divided by the number of pieces. For $[0, 3]$ cut into 3
pieces, $dx = (3 - 0)/3 = 1$:

```
x:  0         1         2         3
    |---------|---------|---------|
      dx = 1    dx = 1    dx = 1
```

**Equal widths are a convenience, not a rule.** You could cut $[0, 3]$ into widths $1$, $0.5$ and $1.5$. Using the
start of each piece (heights $0$, $1$, $2.25$) gives $0 \cdot 1 + 1 \cdot 0.5 + 2.25 \cdot 1.5 = 3.875$, a valid
if rough sum. The only requirement is that in the limit the **widest** piece shrinks to $0$. Then every way of
chopping gives the same answer, $9$. The precise definition (section 9) writes $\Delta x_i$ for this, a separate
width for each piece. Numerical software uses it: thin pieces where the curve changes quickly, wide ones where
it is nearly flat.

### x and dx are different things

They are related, but they have different jobs:

- **$x$ is a position**: *where* you are on the axis. It is $0$, $1.5$, $2.73$, any point in $[0, 3]$.
- **$dx$ is a distance**: *how wide* one piece is. It is a small step, like $0.1$ or $0.01$.

In the sum, $x$ moves from piece to piece and $dx$ stays the same. With $dx = 0.5$ on $[0, 3]$:

```
x:   0    0.5    1    1.5    2    2.5    3
     |-----|-----|-----|-----|-----|-----|
      <--->
       dx = 0.5 (the same for every piece)
```

Watch the red pin (the position $x$) jump from piece to piece while the green bracket (the width $dx$) stays the
same:

![Animation: x squared on 0 to 3 with dx = 0.5. A red pin marks the position x, which jumps 0, 0.5, 1, 1.5, 2, 2.5 from piece to piece, and the height x squared changes with it. A green bracket marks the width dx = 0.5, the same for every piece. The six height times width values add up to 6.875; the exact integral is 9.](images/integrals/x-and-dx.svg)

| piece | starts at $x =$ | height $x^2$ | width $dx$ | height × width |
|---|---|---|---|---|
| 1 | 0 | 0 | 0.5 | 0 |
| 2 | 0.5 | 0.25 | 0.5 | 0.125 |
| 3 | 1 | 1 | 0.5 | 0.5 |
| 4 | 1.5 | 2.25 | 0.5 | 1.125 |
| 5 | 2 | 4 | 0.5 | 2 |
| 6 | 2.5 | 6.25 | 0.5 | 3.125 |
| | **changes** | **changes** (it depends on $x$) | **fixed** | sum $= 6.875$ |

![Still version: all six rectangles, with x taking six values and dx one value.](images/integrals/x-and-dx-still.svg)

So in $\int_0^3 x^2\,dx$, each part has its own job:

| symbol | what it is | its job |
|---|---|---|
| $0$ and $3$ | where $x$ starts and stops | the limits |
| $x$ | a position, running from $0$ to $3$ | says **where** to measure the height |
| $x^2$ | the height at that position | the **value** of the piece |
| $dx$ | the width of a piece | the **size** of the piece |

An everyday picture is a street of houses. $x$ is the **house number**: *which* house. $dx$ is the **width of a
lot**: *how much frontage* each house has. Every house has a different number but the same lot width.

Two common mix-ups:

- **$dx$ is not "$d$ times $x$".** It is one symbol, read "a tiny change in $x$". With $dx = 0.01$ you get the same
  step whether you are at $x = 0.2$ or $x = 2.9$.
- **They share units, but not meaning.** If $x$ is in metres, $dx$ is also in metres. $x$ is a location ("2.5 m from
  the start"); $dx$ is a length ("0.01 m wide"), the way a position on a ruler differs from the length of one mark.

### x moves; f(x) follows

Both $x$ and $f(x)$ change as you go along, but in different ways:

- **$x$ moves on its own.** It is the one you sweep along the axis, step by step: $0$, $0.5$, $1$, …, $3$. You
  choose where it goes.
- **$f(x)$ moves because $x$ moves.** It isn't swept separately. At each position you *compute* it from $x$.
  Change $x$ and $f(x)$ follows.

```
you step x:      0    0.5    1    1.5    2    2.5    3
                 |     |     |     |     |     |     |
                 v     v     v     v     v     v     v
f(x) = x²:       0    0.25   1    2.25   4    6.25   9
```

![Animation: a red dot steps along the x-axis through 0, 0.5, 1, 1.5, 2, 2.5 and 3. At each position x is squared, and a blue dot on the vertical axis shows f(x) = 0, 0.25, 1, 2.25, 4, 6.25, 9. x is chosen; f(x) only follows.](images/integrals/x-drives-fx.svg)

So "$x$ moves" means $x$ is the **input you sweep**, and $f(x)$ is the **output** that comes along with it. That
is also why the width belongs to $x$: $dx$ is a step *in $x$*. You chop the x-axis, not the heights.

**Why the letter matters: formulas with two letters.** With only $x$ around it seems obvious. Take $a \cdot x^2$,
which has two letters. The $d$-letter says which one to sweep; every other letter is held fixed, as a plain
number:

| integral | sweeps $0 \to 3$ | held fixed | answer |
|---|---|---|---|
| $\int_0^3 a x^2\,dx$ | $x$ | $a$ | $9a$ |
| $\int_0^3 a x^2\,da$ | $a$ | $x$ | $4.5\,x^2$ |

Same formula, same limits, different answers. Below, $a = 1$ on the left and $x = 2$ on the right. Sweeping $x$
fills the area under the curve $x^2$; sweeping $a$ fills the area under the straight line $4a$:

![Animation: the formula a times x squared integrated from 0 to 3 two ways. With dx, a = 1 is fixed and a red dot sweeps x, filling the area under x squared, which is 9. With da, x = 2 is fixed and a red dot sweeps a, filling the area under the line 4a, which is 18.](images/integrals/which-letter.svg)

The same thing happens with physical quantities. Distance $= \int v\,dt$ sweeps through **time**. If the speed
also depends on, say, the slope of the road $s$, then $\int v(t, s)\,dt$ holds $s$ fixed and adds up over time.
And it is exactly what happens in the inner integral of a double integral: in $\int\!\!\int (x + y)\,dy\,dx$,
the inner $\int (x + y)\,dy$ sweeps $y$ while $x$ stands still (see section 2 of
[order-of-integration.md](order-of-integration.md)).

![Still version: x = 2 gives f(x) = 4.](images/integrals/x-drives-fx-still.svg)

![Still version: sweeping x gives area 9, sweeping a gives area 18.](images/integrals/which-letter-still.svg)

### "But the height doesn't seem to change"

There are two reasons it can look fixed.

1. **The symbol looks like one thing.** $f(x)$ is written once, but $x$ runs over the whole interval, so
   $f(x)$ stands for a different height at every $x$. For $x^2$ on $[0, 3]$ it goes from $0$ to $9$. The
   formula $\int_0^3 x^2\,dx$ says "use the right height at each place", not "use one height".
2. **Inside one piece we freeze it on purpose.** A rectangle has a flat top. That is the approximation: within
   one piece we pretend the height is constant, so the piece is easy to compute (height × width). The height
   changes *between* pieces, not *inside* one.

So the height is fixed only inside a single piece, and only because we chose to treat it that way. Across the
whole integral it changes all the time.

### Worked example: $x^2$ on $[0, 3]$ with $dx = 1$

A tempting guess is $0 \cdot dx + 1 \cdot dx + 4 \cdot dx + 9 \cdot dx$: the heights at $x = 0, 1, 2, 3$, each
times $dx$. That has one term too many. Four points have only **three gaps** between them, so $[0, 3]$ cut at
$dx = 1$ gives **three pieces**: $[0, 1]$, $[1, 2]$ and $[2, 3]$.

![Animation: x squared on 0 to 3. Four points x = 0, 1, 2, 3 make three pieces. Piece 2 has height 1 at its start and 4 at its end, and a rectangle can use only one of them. Rule A, the start of each piece, gives 0 + 1 + 4 = 5. Rule B, the end of each piece, gives 1 + 4 + 9 = 14. Using all four heights needs a fourth piece on 3 to 4, outside the interval. The exact area 9 lies between.](images/integrals/three-pieces.svg)

Each piece needs **one** height, but the curve rises inside it. Piece 2 runs from $x = 1$ to $x = 2$. At its
start the height is $1^2 = 1$; at its end it is $2^2 = 4$. A rectangle has a flat top, so we must pick one. The
choice has to be made the same way for every piece:

| piece | runs from | height at its **start** | height at its **end** |
|---|---|---|---|
| 1 | $x = 0$ to $x = 1$ | $0^2 = 0$ | $1^2 = 1$ |
| 2 | $x = 1$ to $x = 2$ | $1^2 = 1$ | $2^2 = 4$ |
| 3 | $x = 2$ to $x = 3$ | $2^2 = 4$ | $3^2 = 9$ |
| total (each × width 1) | | $0 + 1 + 4 = 5$ | $1 + 4 + 9 = 14$ |

- **Rule A, use the start of each piece:** the total is $5$. The point $x = 3$ is never used, because it is the
  start of no piece (nothing starts at the right end).
- **Rule B, use the end of each piece:** the total is $14$. The point $x = 0$ is never used, because it is the
  end of no piece.
- **Using all four heights** ($0 + 1 + 4 + 9 = 14$) would need four pieces of width 1, which cover $[0, 4]$, not
  $[0, 3]$.

The exact area is $9$. Rule A is too low, because the curve rises inside each piece and the start is its lowest
point. Rule B is too high, because the end is its highest point. (Textbooks call these the **left sum** and the
**right sum**, because the start of a piece is its left end.)

Both are poor here because with $dx = 1$ the pieces are so wide that the height changes a lot inside each one:
in piece 3 it goes from $4$ to $9$, so "start" and "end" disagree by $5$. A thinner piece leaves the curve less
room to change, so the start and end heights get closer, and so do the two sums. Make $dx$ smaller and both close
in on $9$ from both sides:

![Animation: x squared on 0 to 3 with dx = 1, 0.5, 0.1 and 0.01. Rule A (start of each piece) gives 5, 6.875, 8.555, 8.955; Rule B (end of each piece) gives 14, 11.375, 9.455, 9.045. On a number line below, the two markers close in on 9 from both sides.](images/integrals/thinner-pieces.svg)

| $dx$ | pieces | Rule A: start (left sum) | Rule B: end (right sum) |
|---|---|---|---|
| 1 | 3 | 5 | 14 |
| 0.5 | 6 | 6.875 | 11.375 |
| 0.1 | 30 | 8.555 | 9.455 |
| 0.01 | 300 | 8.955 | 9.045 |
| $\to 0$ | $\to \infty$ | $\to 9$ | $\to 9$ |

With $dx = 0.01$ the sum uses the heights at $x = 0, 0.01, 0.02, \dots, 2.99$, not only at whole numbers:
$0^2 \cdot 0.01 + 0.01^2 \cdot 0.01 + \dots + 2.99^2 \cdot 0.01 \approx 8.955$. The integral is what this
settles on as $dx \to 0$: exactly $9$.

![Still version: the rectangles for both rules outlined over the exact area 9.](images/integrals/three-pieces-still.svg)

### Why freezing the height is allowed

Freezing the height ignores a small sliver between the flat top and the curve. Below, one piece of $x^2$ starts at
$x = 1.5$ and gets thinner. On the right it is stretched back to the same width so you can compare shapes. As
the piece gets thinner, the curve has less room to rise, the top becomes almost flat, and the red sliver (the
part we ignore) almost disappears:

![Animation: one strip of x squared starting at x = 1.5, with width 1, 0.5, 0.2 and 0.05. On the right, the same strip zoomed to a fixed width: its top flattens and the red sliver between the flat top and the curve shrinks from about 45 percent to about 3 percent of the piece.](images/integrals/inside-one-piece.svg)

| width $dx$ | height at left edge | height at right edge | height changes by | red sliver (share of the piece) |
|---|---|---|---|---|
| 1 | 2.25 | 6.25 | 178% | 44.9% |
| 0.5 | 2.25 | 4 | 78% | 27.0% |
| 0.2 | 2.25 | 2.89 | 28% | 12.2% |
| 0.05 | 2.25 | 2.4025 | 7% | 3.3% |

![Still version: the strip at width 0.5, with a flat top at 2.25 and a right edge at 4.](images/integrals/inside-one-piece-still.svg)

Each sliver is roughly a triangle with width $dx$ and height about $f'(x)\,dx$, so its area is about
$\tfrac12 f'(x)\,dx^2$. There are $(b-a)/dx$ pieces, so the total of all the slivers is about

$$\tfrac12\,\big(f(b) - f(a)\big)\,dx \;\longrightarrow\; 0 \quad\text{as } dx \to 0.$$

For $x^2$ on $[0, 3]$ (left edges, exact answer $9$) that predicts an error of $4.5\,dx$, and it matches:

| pieces | $dx$ | sum | error | $4.5\,dx$ |
|---|---|---|---|---|
| 8 | 0.375 | 7.383 | 1.617 | 1.688 |
| 20 | 0.15 | 8.336 | 0.664 | 0.675 |
| 60 | 0.05 | 8.776 | 0.224 | 0.225 |
| 300 | 0.01 | 8.955 | 0.045 | 0.045 |

Every sliver gets smaller, and so does the total of all of them, even though there are more of them. In the
limit the error is exactly $0$. That is why the integral is exact even though every piece was "wrong".

One more detail: the pieces don't *have* to be the same size. Equal sizes are just convenient. The precise
definition (section 9) allows any sizes, as long as the widest piece shrinks to 0.

## 1. One rectangle

![Left: the shaded area under x² from 0 to 3. Right: one thin rectangle of width Δx and height f(x).](images/integrals/slice.svg)

Take one thin slice of the area and treat it as a rectangle:

- its **width** is a small step along the x-axis, $\Delta x$
- its **height** is how tall the curve is there, $f(x)$
- its **area** is height × width, $f(x)\,\Delta x$

The slice isn't quite a rectangle, because the curve keeps moving across its width. But the thinner the
slice, the less the curve can change inside it, and the smaller the mistake.

## 2. Add the rectangles: big sigma

Split $[a, b]$ into $n$ strips of equal width:

$$\Delta x = \frac{b - a}{n}, \qquad x_i = a + i\,\Delta x$$

Here $x_i$ is the right-hand edge of strip number $i$. Adding all $n$ rectangles gives the estimate:

$$\text{area} \approx f(x_1)\,\Delta x + f(x_2)\,\Delta x + \dots + f(x_n)\,\Delta x = \sum_{i=1}^{n} f(x_i)\,\Delta x$$

$\Sigma$ is the Greek capital S, for **sum**. Read it as "let $i$ run from $1$ to $n$, and add up what's on
the right". This is called a **Riemann sum**.

**By hand, with 3 rectangles.** $\Delta x = (3 - 0)/3 = 1$, and the right-hand edges are $1, 2, 3$:

$$\sum_{i=1}^{3} f(x_i)\,\Delta x = 1^2\cdot 1 + 2^2\cdot 1 + 3^2\cdot 1 = 1 + 4 + 9 = 14$$

That is well above $9$, because each rectangle pokes out over the curve.

## 3. Use more rectangles

![The same area covered by 3, 6, 12 and 48 rectangles. The overshoot above the curve shrinks each time.](images/integrals/refine.svg)

The part that sticks out above the curve is the error, and it shrinks as $n$ grows.

| n | Δx | sum (right edge) | error |
|---:|---:|---:|---:|
| 3 | 1 | 14.0000 | 5.0000 |
| 6 | 0.5 | 11.3750 | 2.3750 |
| 12 | 0.25 | 10.1563 | 1.1563 |
| 48 | 0.0625 | 9.2832 | 0.2832 |
| 1000 | 0.003 | 9.0135 | 0.0135 |
| 10000 | 0.0003 | 9.0014 | 0.0014 |

No finite $n$ gives exactly $9$. But we can get as close to $9$ as we like by taking $n$ large enough.

## 4. From Σ to ∫

The integral sign is a stretched letter **S**, also for "sum". Leibniz chose it for that reason. Each part
of the finite sum has a matching part in the integral:

| Finite sum | Integral | Meaning |
|:---:|:---:|---|
| $\sum$ | $\int$ | add them all up |
| $i = 1$ to $n$ | $a$ to $b$ | where to start and stop |
| $f(x_i)$ | $f(x)$ | height of a rectangle |
| $\Delta x$ | $dx$ | width of a rectangle |
| $f(x_i)\,\Delta x$ | $f(x)\,dx$ | area of one rectangle |

So $\int_a^b f(x)\,dx$ reads as: "from $a$ to $b$, add up height × width over infinitely many, infinitely
thin rectangles".

**$\Delta x$ or $dx$?** Use $\Delta x$ for a real, measurable width such as $0.25$. Use $dx$ once the limit
has been taken. $dx$ also says which variable we are slicing along.

### What "infinitely many" really means

"Infinitely many rectangles added up" is the right picture, but nobody literally adds infinitely many
things. Taken at face value, each width would be $0$, and the total would be the meaningless
$\infty \cdot 0$.

What we do is work out the sum for $n$ rectangles, then ask which number it approaches as $n$ grows. That
number is the **limit**, and the integral is *defined* to be it. The integral is therefore exact, even
though every sum on the way to it is only an estimate.

**More pieces means thinner pieces.** With equal pieces, $dx = (\text{length of the interval}) \div
(\text{number of pieces})$. On $[0, 3]$:

| pieces $n$ | $dx = 3/n$ |
|---|---|
| 3 | 1 |
| 30 | 0.1 |
| 3 000 | 0.001 |
| 3 000 000 | 0.000001 |
| $\to \infty$ | $\to 0$ |

Watch $n$ grow while $dx$ shrinks. The sum for $x^2$ on $[0, 3]$ climbs towards $9$, and both bars drain away:

![Animation: x squared on 0 to 3 cut into 3, 6, 15, 30, 300 and 3000 pieces. dx = 3 divided by n shrinks from 1 to 0.001, the sum rises from 5 towards 9, and the bars for dx and for the error shrink to nothing. The last frame shows the exact area 9 as the limit.](images/integrals/dx-shrinks.svg)

| $n$ | $dx$ | sum (start of each piece) | error $= 9 - \text{sum}$ |
|---|---|---|---|
| 3 | 1 | 5 | 4 |
| 6 | 0.5 | 6.875 | 2.125 |
| 15 | 0.2 | 8.12 | 0.88 |
| 30 | 0.1 | 8.555 | 0.445 |
| 300 | 0.01 | 8.95505 | 0.04495 |
| 3 000 | 0.001 | 8.995501 | 0.004499 |
| $\to \infty$ | $\to 0$ | $\to 9$ | $\to 0$ |

![Still version: 30 pieces with dx = 0.1 and a sum of 8.555.](images/integrals/dx-shrinks-still.svg)

So is $dx$ "almost zero" when there are infinitely many pieces? As a picture, yes. Precisely:

- **There is no step where $n$ is $\infty$.** For any actual number of pieces, $dx$ is an ordinary positive
  number like $0.001$, and the sum is an ordinary sum. The integral is the number those sums settle on. You never
  reach infinitely many pieces or $dx = 0$; you only look at where the sums are heading.
- **"Almost zero" is not a value.** Any positive number you could name, however tiny, could be made smaller.
  There is no single "almost zero" $dx$, only the trend $dx \to 0$.
- **In the finished formula, $dx$ is not a number.** In $\int_0^3 x^2\,dx$ it is a reminder of where the formula
  came from ("height × width, added up") and it says which variable you step along: $x$. Everything else is
  either computed from $x$ (like $x^2$) or held fixed (see "x moves; f(x) follows" above).

Leibniz, who invented the $dx$ notation, did think of $dx$ as an "infinitely small" width. The picture is
useful and is why the notation works so well. In the 1800s it was replaced by limits, because nobody could say
exactly what an infinitely small number was. (In the 1960s, non-standard analysis made such numbers rigorous
after all, but ordinary calculus uses limits.)

## 5. Taking the limit by hand

For $x^2$ on $[0, 3]$ we can do this exactly. With $\Delta x = 3/n$ and $x_i = 3i/n$:

$$\sum_{i=1}^{n} \left(\frac{3i}{n}\right)^2 \frac{3}{n} = \frac{27}{n^3}\sum_{i=1}^{n} i^2$$

Now use the known formula $\sum_{i=1}^{n} i^2 = \frac{n(n+1)(2n+1)}{6}$:

$$\frac{27}{n^3}\cdot\frac{n(n+1)(2n+1)}{6} = 9 + \frac{27}{2n} + \frac{9}{2n^2}$$

Check it with $n = 3$: $9 + 4.5 + 0.5 = 14$, the same as before.

The $9$ doesn't depend on $n$. The other two terms are the error, and both go to $0$ as $n \to \infty$:

$$\int_0^3 x^2\,dx = 9$$

## 6. Where to measure the height

We used the right-hand edge of each strip, but any point in the strip is allowed.

![Six rectangles with the height taken at the left edge, the midpoint and the right edge of each strip.](images/integrals/sample-points.svg)

| n | left edge | midpoint | right edge |
|---:|---:|---:|---:|
| 6 | 6.8750 | 8.9375 | 11.3750 |
| 12 | 7.9063 | 8.9844 | 10.1563 |
| 100 | 8.8655 | 8.9998 | 9.1355 |
| 1000 | 8.9865 | 9.0000 | 9.0135 |

All three head to $9$. They get there at different speeds:

- **Left and right edges:** the error shrinks like $1/n$. Twice the rectangles, about half the error.
- **Midpoint:** the error shrinks like $1/n^2$ for smooth curves. Twice the rectangles, about a quarter of
  the error. The bit missed on one side of the midpoint nearly cancels the extra bit on the other side.

### Why they must agree

Our curve is rising, so left-edge rectangles all fit under it and right-edge rectangles all cover it. The
true area is trapped between the two sums:

$$L_n \le \text{area} \le R_n$$

Subtract one from the other, and everything cancels except the last right-hand rectangle and the first
left-hand one:

$$R_n - L_n = \bigl(f(b) - f(a)\bigr)\,\Delta x = \bigl(f(b) - f(a)\bigr)\frac{b-a}{n} \;\to\; 0$$

The gap closes, so only one number fits between them. For $n = 6$ the gap is $9 \times 0.5 = 4.5$, which
matches $11.375 - 6.875$.

## 7. Area below the axis counts as negative

Where the curve is below the x-axis, $f(x)$ is negative, so height × width is negative too. The integral
gives the **signed** area: the part above the axis minus the part below it.

![sin x from 0 to 2π, with an area of +2 above the axis and −2 below it.](images/integrals/signed-area.svg)

$$\int_0^{2\pi} \sin x\,dx = 2 + (-2) = 0$$

### Watch the total

The animation adds up $\int_0^{2\pi} \sin x\,dx$ piece by piece and tracks the running total on a number line:

![Animation. sin x from 0 to 2π is cut into 12 pieces. Pieces above the axis rise as blue rectangles and pieces below drop as red ones. A dot on a number line moves right for each blue piece, reaching +2, then left for each red piece, back to 0. Finally the red pieces flip up, turning yellow, and the dot runs on to 4.](images/integrals/signed-area-animated.svg)

1. **Chop:** $[0, 2\pi]$ is cut into 12 strips.
2. **Multiply:** each strip becomes a rectangle of height $\sin x$ × width. Where $\sin x$ is positive the rectangle
   goes **up** (blue). Where it is negative, height × width is a negative number, and the rectangle hangs **down**
   (red).
3. **Add, with signs:** each piece is added to the total in turn. The six blue pieces push the dot right, up to
   about $+2$. The six red pieces are negative numbers, so adding them pushes it **back left**, by the same amount,
   to exactly $0$. Nothing about the shading is lost: the bar shows $+2$ and $-2$, and the integral reports their
   sum.
4. **Ignore the signs:** if you want the total shaded area instead, flip the red pieces up, which is what $|\sin x|$
   does. Now every piece pushes right, and the total is $2 + 2 = 4$.

So the integral isn't measuring "how much paint", it's measuring "how far the running total ends up". The two
agree only when the curve never goes below the axis.

**Why signed is the right choice.** If $f$ is a velocity, a negative value means moving backwards. The
integral then gives your **net** change in position, and that has to subtract the backward parts. With
$v(t) = \sin t$ over $[0, 2\pi]$ you go forward 2 m, come back 2 m, and end where you started: $\int v\,dt = 0$.
The distance you actually walked is $\int |v|\,dt = 4$ m. Both are useful, and they answer different questions.

## 8. The shortcut: the fundamental theorem of calculus

Working out a limit of sums every time would be painful. Luckily, integration undoes differentiation, and
the rectangles show why.

Let $A(x)$ be the area from $a$ up to $x$. Now move the right-hand edge along by a small $h$:

![The area A(x) up to x, plus one new strip of width h and height f(x).](images/integrals/ftc.svg)

The area grows by one new strip, which is nearly a rectangle of height $f(x)$ and width $h$:

$$A(x + h) - A(x) \approx f(x)\,h \quad\Longrightarrow\quad \frac{A(x+h) - A(x)}{h} \approx f(x)$$

As $h \to 0$, the left side becomes the derivative of $A$, and for a continuous $f$ the approximation
becomes exact:

$$A'(x) = f(x)$$

In words: **the area grows at a rate equal to the height of the curve.** So to find an area, find any
function $F$ whose derivative is $f$ (an *antiderivative*), and subtract its values at the two ends:

$$\int_a^b f(x)\,dx = F(b) - F(a)$$

For our example, $F(x) = \frac{x^3}{3}$, because its derivative is $x^2$:

$$\int_0^3 x^2\,dx = \frac{3^3}{3} - \frac{0^3}{3} = 9 - 0 = 9$$

That is the same $9$ as the limit in section 5, in one line.

### Worked example: three intervals, two ways

The formula has the same shape on any interval $[a, b]$. Only the start $a$, the end $b$, and therefore $dx$
change:

```
dx  = (b − a) / n                   width of each piece
x_k = a + k · dx                    where piece k starts (k = 0, 1, …, n − 1)
```

The first piece starts at $a$, each next one is $dx$ further along, and the last one starts at $b - dx$:

$$\int_a^b x^2\,dx = \lim_{n \to \infty} \sum_{k=0}^{n-1} (a + k\,dx)^2\,dx, \qquad dx = \frac{b - a}{n}$$

Here it is on $[0, 3]$, $[-2, 4]$ and $[2, 6]$ at once. A red pin starts at $a$ in each panel and steps along by
$dx = 1$. Then $dx$ shrinks, and finally the shortcut gives the exact values:

![Animation: x squared integrated over 0 to 3, minus 2 to 4 and 2 to 6, side by side. With dx = 1 a red pin starts at a and steps along, giving sums 5, 19 and 54. With dx = 0.5, 0.1 and 0.01 the sums close in on the exact values 9, 24 and 208/3, which the last frame works out with x cubed over 3.](images/integrals/three-intervals.svg)

| | $[0, 3]$ | $[-2, 4]$ | $[2, 6]$ |
|---|---|---|---|
| $a$, $b$ | $0$, $3$ | $-2$, $4$ | $2$, $6$ |
| length $b - a$ | $3$ | $6$ | $4$ |
| $dx = (b - a)/n$ | $3/n$ | $6/n$ | $4/n$ |
| $x_k = a + k\,dx$ | $0 + k \cdot 3/n$ | $-2 + k \cdot 6/n$ | $2 + k \cdot 4/n$ |
| with $dx = 1$: $n =$ | $3$ | $6$ | $4$ |
| positions $x$ | $0, 1, 2$ | $-2, -1, 0, 1, 2, 3$ | $2, 3, 4, 5$ |
| heights $x^2$ | $0, 1, 4$ | $4, 1, 0, 1, 4, 9$ | $4, 9, 16, 25$ |
| sum, $dx = 1$ | $5$ | $19$ | $54$ |
| sum, $dx = 0.5$ | $6.875$ | $21.25$ | $61.5$ |
| sum, $dx = 0.1$ | $8.555$ | $23.41$ | $67.74$ |
| sum, $dx = 0.01$ | $8.955$ | $23.940$ | $69.173$ |
| exact | $9$ | $24$ | $\frac{208}{3} \approx 69.33$ |

![Still version: dx = 1 completed on all three intervals, with sums 5, 19 and 54.](images/integrals/three-intervals-still.svg)

**Way 1: the shortcut.** $F(x) = \frac{x^3}{3}$, so $\int_a^b x^2\,dx = \frac{b^3}{3} - \frac{a^3}{3}$:

$$\int_0^3 x^2\,dx = \Bigl[\tfrac{x^3}{3}\Bigr]_0^3 = \frac{27}{3} - \frac{0}{3} = 9$$

$$\int_{-2}^4 x^2\,dx = \Bigl[\tfrac{x^3}{3}\Bigr]_{-2}^4 = \frac{64}{3} - \frac{-8}{3} = \frac{64}{3} + \frac{8}{3} = \frac{72}{3} = 24$$

$$\int_2^6 x^2\,dx = \Bigl[\tfrac{x^3}{3}\Bigr]_2^6 = \frac{216}{3} - \frac{8}{3} = \frac{208}{3} \approx 69.33$$

Watch the sign on $[-2, 4]$: $(-2)^3 = -8$, and subtracting a negative adds it. The part left of $0$ is still
positive area, because $x^2$ is never negative there.

**Way 2: the limit of the sums, no shortcut.** Write $L = b - a$, so $dx = L/n$. Expand the square,
$(a + k\,dx)^2 = a^2 + 2a\,k\,dx + k^2\,dx^2$, and add each part using

$$0 + 1 + \dots + (n-1) = \frac{n(n-1)}{2}, \qquad 0^2 + 1^2 + \dots + (n-1)^2 = \frac{(n-1)\,n\,(2n-1)}{6}$$

That gives

$$\text{sum} = a^2 L + a L^2 \Bigl(1 - \frac1n\Bigr) + \frac{L^3}{6}\Bigl(1 - \frac1n\Bigr)\Bigl(2 - \frac1n\Bigr)$$

and as $n \to \infty$ the $\frac1n$ terms vanish:

$$\int_a^b x^2\,dx = a^2 L + a L^2 + \frac{L^3}{3}$$

| interval | $a$ | $L$ | $a^2 L$ | $a L^2$ | $L^3/3$ | total |
|---|---|---|---|---|---|---|
| $[0, 3]$ | $0$ | $3$ | $0$ | $0$ | $9$ | $9$ |
| $[-2, 4]$ | $-2$ | $6$ | $24$ | $-72$ | $72$ | $24$ |
| $[2, 6]$ | $2$ | $4$ | $16$ | $32$ | $\frac{64}{3}$ | $\frac{208}{3}$ |

Both ways agree, as they must: the shortcut is a fast way of getting the limit. To see the $\frac1n$ terms at
work, put $n = 6$ into the sum for $[-2, 4]$: $24 - 72 \cdot \frac56 + 36 \cdot \frac56 \cdot \frac{11}{6} =
24 - 60 + 55 = 19$, the $dx = 1$ sum from the table.

Three slips to watch for:

- **Forgetting the "$a +$".** On $[2, 6]$ the positions are $2 + k\,dx$, not $k\,dx$. Leaving out the $2$ computes
  $\int_0^4 x^2\,dx$ instead.
- **Negative $x$, positive height.** On $[-2, 4]$, $x$ starts at $-2$ but $(-2)^2 = 4$. Only a negative *height*
  makes negative area (section 7).
- **The width depends only on the length.** $[0, 3]$ and $[5, 8]$ both have length $3$, so both get
  $dx = 3/n$. Their positions and heights differ.

## 9. Going further: the precise definition

The strips don't have to be equally wide. The general definition (Riemann's) goes like this:

1. Cut $[a, b]$ at any points $a = x_0 < x_1 < \dots < x_n = b$. Strip $i$ has width
   $\Delta x_i = x_i - x_{i-1}$.
2. Pick any point $x_i^*$ inside each strip to measure the height.
3. Form the sum $\sum_{i=1}^{n} f(x_i^*)\,\Delta x_i$.
4. Let the width of the **widest** strip go to $0$.

If the sums approach the same number however you cut and whichever points you pick, $f$ is **integrable**,
and that number is $\int_a^b f(x)\,dx$. It has to be the widest strip that shrinks: having more strips isn't
enough if one of them stays fat.

**When does it work?** Every continuous function on $[a, b]$ is integrable. So is a bounded function with
finitely many jumps, because the strips containing the jumps get so thin that they stop mattering.

**When does it fail?** Take the function that is $1$ at every rational number and $0$ at every irrational
one. Every strip, however thin, contains both kinds. On $[0, 1]$, choosing rational points always gives a
sum of $1$, and choosing irrational points always gives $0$. The sums never agree, so the Riemann integral
doesn't exist.

## 10. It isn't only about area

The same idea works for anything of the form "rate × small step, added up". The units multiply, just like
height × width:

| $f(x)$ | $dx$ | $\int f(x)\,dx$ |
|---|---|---|
| speed (m/s) | time (s) | distance (m) |
| power (W) | time (s) | energy (J) |
| force (N) | distance (m) | work (J) |
| probability density | range of values | probability |

Over a short time $dt$, the speed $v(t)$ barely changes, so the distance covered is about $v(t)\,dt$. Add up
all those small distances and you have the whole trip: $\int_a^b v(t)\,dt$.

The same "chop into pieces you can measure, then add them up" gives most of the famous formulas: the area of a
circle from thin rings ($\int_0^R 2\pi r\,dr = \pi R^2$), the volumes of a cone and a sphere, the surface of a sphere,
$\tfrac12 at^2$, $\tfrac12 mv^2$, escape velocity and more. See
[formulas-from-integrals.md](formulas-from-integrals.md).

Integrals over an infinite range, like $\int_1^\infty \frac{1}{x^2}\,dx = 1$, or up to a spike, like
$\int_0^1 \frac{1}{\sqrt x}\,dx = 2$, are covered in [improper-integrals.md](improper-integrals.md).

## Summary

| Step | What we have | In symbols |
|---|---|---|
| 1 | one rectangle | $f(x)\,\Delta x$ |
| 2 | $n$ rectangles: an estimate | $\sum_{i=1}^{n} f(x_i)\,\Delta x$ |
| 3 | let $n \to \infty$: the exact value | $\int_a^b f(x)\,dx$ |
| 4 | the shortcut | $F(b) - F(a)$ |
