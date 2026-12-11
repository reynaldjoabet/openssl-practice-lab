# Fourier: building signals out of waves

Play three piano keys at once and one tangled vibration reaches your ear, but you hear three notes. Your ear has
split the signal into its frequencies. Fourier analysis does the same with maths:

> Any reasonable repeating signal is a sum of pure sine and cosine waves. The maths tells you exactly how much of
> each one.

[Taylor series](taylor-series.md) build functions out of powers of $x$. Fourier series build them out of waves.

## 1. A square out of curves

It sounds unlikely, so test it on about the least wave-like shape there is: a square wave that is $+1$ for the
first half of each cycle and $-1$ for the second.

![A square wave approximated by 1, 2, 5 and 25 sine waves. The sum gets flatter on top and steeper at the sides.](images/fourier/square-wave.svg)

The recipe is:

$$f(x) = \frac{4}{\pi}\left(\sin x + \frac{\sin 3x}{3} + \frac{\sin 5x}{5} + \frac{\sin 7x}{7} + \dots\right)$$

$\sin x$ gets the basic rhythm right. $\sin 3x$ is three times as fast and a third as strong: it pushes the top
down in the middle and fills out the shoulders. Every further wave sharpens the corners a little more.

At the middle of the flat top, $x = \frac{\pi}{2}$, where the true value is $1$:

| waves | sum |
|---:|---:|
| 1 | 1.2732 |
| 2 | 0.8488 |
| 3 | 1.1035 |
| 5 | 1.0631 |
| 25 | 1.0127 |
| 100 | 0.9968 |

## 2. The general recipe

For a function that repeats every $2\pi$:

$$f(x) = \frac{a_0}{2} + \sum_{n=1}^{\infty}\bigl(a_n \cos nx + b_n \sin nx\bigr)$$

- $\frac{a_0}{2}$ is the average level
- $n$ is the frequency: how many full waves fit into one cycle
- $a_n$ and $b_n$ say how much of each wave to use

Two kinds of wave are needed because a wave can start anywhere in its cycle. Mixing a sine and a cosine of the
same frequency gives a wave with any starting point.

The question is how to find $a_n$ and $b_n$.

## 3. The trick: multiply and take the area

To find out how much $\sin 3x$ is hiding in a signal, **multiply the signal by $\sin 3x$ and integrate over one
cycle.** It works because of this:

![sin 2x times itself is never negative, with total area π. sin 2x times sin 3x has positive and negative areas that cancel to 0.](images/fourier/orthogonality.svg)

- A wave times **itself** is never negative, so area builds up: it comes to $\pi$.
- A wave times a wave of a **different** frequency is in step half the time and out of step the other half. The
  areas cancel exactly: $0$.

$$\int_0^{2\pi} \sin mx\,\sin nx\,dx = \begin{cases}\pi & m = n\\ 0 & m \neq n\end{cases} \qquad (m, n \ge 1)$$

So the multiplication is a filter: every wave in the signal vanishes except the one you asked about. Divide by
$\pi$ and you have its strength:

$$a_n = \frac{1}{\pi}\int_0^{2\pi} f(x)\cos nx\,dx, \qquad b_n = \frac{1}{\pi}\int_0^{2\pi} f(x)\sin nx\,dx$$

This is the same idea as finding a vector's $x$-component by taking its dot product with the $x$-axis. The waves
are perpendicular directions (the word is *orthogonal*), and the integral is the dot product.

## 4. Working out the square wave

Here $f$ is $+1$ from $0$ to $\pi$ and $-1$ from $\pi$ to $2\pi$. The cosine terms and the average all come out
as $0$. For the sines:

$$b_n = \frac{1}{\pi}\left(\int_0^{\pi}\sin nx\,dx - \int_{\pi}^{2\pi}\sin nx\,dx\right) = \frac{2}{n\pi}\bigl(1 - \cos n\pi\bigr)$$

$\cos n\pi$ is $-1$ for odd $n$ and $+1$ for even $n$, so:

$$b_n = \begin{cases}\dfrac{4}{n\pi} & n \text{ odd}\\[2mm] 0 & n \text{ even}\end{cases}$$

| n | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
|---|---:|---:|---:|---:|---:|---:|---:|
| $b_n$ | 1.2732 | 0 | 0.4244 | 0 | 0.2546 | 0 | 0.1819 |

That is the recipe from section 1.

## 5. Two ways to see one signal

The list of strengths is called the **spectrum**. It holds the same information as the signal, arranged by
frequency instead of by time.

![Left: a tangled signal over one second. Right: its spectrum, just two bars, strength 1 at 3 Hz and 0.5 at 8 Hz.](images/fourier/spectrum.svg)

The signal on the left is $\sin(2\pi \cdot 3t) + 0.5\sin(2\pi \cdot 8t)$. That is hard to see in the graph, and
obvious in the spectrum.

This is why the method is so useful. Many problems that are hard on one side are easy on the other:

| Task | In the spectrum |
|---|---|
| remove a 50 Hz mains hum | delete one bar |
| turn up the bass | make the low bars taller |
| compress an image or sound | drop the bars nobody will notice |

JPEG and MP3 both do the last one, using close relatives of the Fourier transform.

## 6. Signals that don't repeat: the Fourier transform

A single clap doesn't repeat. Treat it as a signal whose period is very long, and let the period go to infinity.
The gaps between the allowed frequencies shrink to nothing, the bars merge into a continuous curve, and the sum
becomes an integral:

$$\hat f(\nu) = \int_{-\infty}^{\infty} f(t)\,e^{-2\pi i \nu t}\,dt$$

$\nu$ (nu) is the frequency and $\hat f(\nu)$ says how much of it there is. Going back is almost the same formula:

$$f(t) = \int_{-\infty}^{\infty} \hat f(\nu)\,e^{2\pi i \nu t}\,d\nu$$

**Where did sine and cosine go?** They are both inside the exponential, by Euler's formula
$e^{ix} = \cos x + i\sin x$. One complex number $\hat f(\nu)$ stores two things: its size is the strength of the
wave, and its angle is the wave's starting point. The trick is still "multiply by the wave and take the area".

## 7. On a computer: the FFT

A computer has $N$ samples, not a continuous curve, so the integral goes back to being a sum, the **discrete
Fourier transform**:

$$X_k = \sum_{n=0}^{N-1} x_n\,e^{-2\pi i k n / N}$$

Done directly, that is $N$ multiplications for each of $N$ frequencies: $N^2$ in total. The **fast Fourier
transform** notices that the even-numbered and odd-numbered samples are each a half-size version of the same
problem, and keeps halving. That brings it down to about $N \log_2 N$:

| N | $N^2$ | $N \log_2 N$ |
|---:|---:|---:|
| 1 000 | 1 000 000 | about 10 000 |
| 1 000 000 | 10¹² | about 20 000 000 |

For a million samples it is around 50 000 times less work. The result is the same, not an approximation.

**How fast must you sample?** More than twice the highest frequency in the signal. Sample too slowly and fast waves
disguise themselves as slow ones (*aliasing*), like wheels that seem to turn backwards on film. We hear up to
about 20 kHz, which is why CDs use 44.1 kHz.

## 8. Going further

**The overshoot that won't go away.** Look at the spikes beside each jump in section 1. More waves make them
narrower but not shorter. The peak settles at about $1.179$, not $1$:

| waves | highest point |
|---:|---:|
| 5 | 1.1823 |
| 25 | 1.1791 |
| 100 | 1.1790 |

This is the **Gibbs phenomenon**: an overshoot of about 9% of the size of the jump (which is $2$ here). Yet at any
*fixed* point away from the jump, the sum does settle on the right value, because the spike moves past it.

**Smoothness shows in the spectrum.** A jump needs lots of high frequencies, so the square wave's strengths fall
slowly, like $\frac{1}{n}$. A triangle wave has corners but no jumps, and its strengths fall like $\frac{1}{n^2}$. The
smoother the signal, the faster its spectrum dies away, and the better it compresses.

**Short in time means wide in frequency.** A brief click contains nearly every frequency, while a pure note has to
last a long time. You can't have both a precise moment and a precise frequency. In quantum physics, this same fact
is Heisenberg's uncertainty principle. The [bell curve](probability-distributions.md) is the best possible
compromise, and its transform is another bell curve.

**A connection to TLS.** Multiplying two long polynomials the school way takes about $N^2$ steps. Transform both,
multiply matching entries, and transform back, and it takes about $N \log N$. The post-quantum key exchange ML-KEM
(the `MLKEM768` in the TLS group `X25519MLKEM768`) does this with the **number-theoretic transform**: a Fourier
transform that uses whole numbers modulo $3329$ in place of $e^{2\pi i/N}$, so there is no rounding at all.

**Taylor or Fourier?**

| | Taylor | Fourier |
|---|---|---|
| Built from | powers: $1, x, x^2, \ldots$ | waves: $\sin nx, \cos nx$ |
| Coefficients from | derivatives at one point | integrals over a whole cycle |
| Best at | one neighbourhood | the whole cycle at once |
| Copes with jumps | no | yes, apart from the overshoot |

## Summary

| Idea | In short |
|---|---|
| Fourier series | a repeating signal = a sum of waves |
| Finding each strength | multiply by that wave, integrate over a cycle, divide by $\pi$ |
| Why it works | different frequencies cancel to zero area |
| Spectrum | the same signal, listed by frequency |
| Fourier transform | the version for signals that don't repeat |
| FFT | the same result in $N \log N$ steps, not $N^2$ |
