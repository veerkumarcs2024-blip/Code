<h2><a href="https://www.naukri.com/code360/problems/matrix-median_873378" target="_blank" rel="noopener noreferrer">Matrix Median</a></h2>

| | |
|---|---|
| **Difficulty** | Medium |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/matrix-median_873378) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-have-been-given-a-matrix-of-n-rows-and-m-columns-filled-up-with-integers-where-every-row-is-sorted-in-non-decreasing-order-your-task-is-to-find-the-overall-median-of-the-matrix-i-e-if-all-elements-of-the-matrix-are-written-in-a-single-line-then-you-need-to-return-the-median-of-that-linear-array">You have been given a matrix of ‘N’ rows and ‘M’ columns filled up with integers where every row is sorted in non-decreasing order. Your task is to find the overall median of the matrix i.e if all elements of the matrix are written in a single line, then you need to return the median of that linear array.</h4>

<h4 id="the-median-of-a-finite-list-of-numbers-is-the-middle-number-when-those-numbers-are-listed-in-order-from-smallest-to-greatest-if-there-is-an-odd-number-of-observations-the-middle-one-is-picked-for-example-consider-the-list-of-numbers-1-3-3-6-7-8-9-this-list-contains-seven-numbers-the-median-is-the-fourth-of-them-which-is-6">The median of a finite list of numbers is the &quot;middle&quot; number when those numbers are listed in order from smallest to greatest. If there is an odd number of observations, the middle one is picked. For example, consider the list of numbers [1, 3, 3, 6, 7, 8, 9]. This list contains seven numbers. The median is the fourth of them, which is 6.</h4>

<h5 id="input-format">Input Format:</h5>

<pre><code>The first line contains a single integer ‘T’ representing the number of test cases. 

The first line of each test case will contain two integers ‘N’ and ‘M’ denoting the number of rows and columns, respectively.

Next ‘N’ lines contain ‘M’ space-separated integers each denoting the elements in the matrix.
</code></pre>

<h5 id="output-format">Output Format:</h5>

<pre><code>For each test case, print an integer which is the overall median of the given matrix.

Output for every test case will be printed in a separate line.
</code></pre>

<h5 id="note">Note:</h5>

<pre><code>You don’t need to print anything; It has already been taken care of. Just implement the given function.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= &#39;T&#39; &lt;= 50
1 &lt;= &#39;N&#39; , &#39;M&#39; &lt;= 100
1 &lt;= &#39;MATRIX&#39;[&#39;I&#39;][&#39;J&#39;] &lt;= 10 ^ 5
&#39;N&#39; * &#39;M&#39; is always an odd number.

Where &#39;MATRIX&#39;[&#39;I&#39;][&#39;J&#39;]  denotes the value at (&#39;I&#39;, &#39;J&#39;)th cell in the matrix.

Time limit: 1 sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>2
1 3
1 2 3
3 3
2 6 9
1 5 11
3 7 8
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>2
6
</code></pre>

<h5 id="explanation-of-sample-input-1">Explanation of sample input 1:</h5>

<pre><code>In the first test case, the overall median of the matrix is 2.

In the second test case, the overall median of the matrix is 6.
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>2
3 3
2 6 8
1 4 7
6 8 9
3 5
1 2 6 6 10
2 4 4 5 7
2 5 5 6 6
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>2
5
</code></pre>

<h5 id="explanation-for-sample-input-2">Explanation for sample input 2:</h5>

<pre><code>In the first test case, the overall median of the matrix is 2.

In the second test case, the overall median of the matrix is 5.
</code></pre>
