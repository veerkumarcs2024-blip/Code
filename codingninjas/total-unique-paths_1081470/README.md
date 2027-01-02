<h2><a href="https://www.naukri.com/code360/problems/total-unique-paths_1081470" target="_blank" rel="noopener noreferrer">Unique Paths</a></h2>

| | |
|---|---|
| **Difficulty** | Medium |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/total-unique-paths_1081470) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-are-present-at-point-a-which-is-the-top-left-cell-of-an-m-x-n-matrix-your-destination-is-point-b-which-is-the-bottom-right-cell-of-the-same-matrix-your-task-is-to-find-the-total-number-of-unique-paths-from-point-a-to-point-b-in-other-words-you-will-be-given-the-dimensions-of-the-matrix-as-integers-m-and-n-your-task-is-to-find-the-total-number-of-unique-paths-from-the-cell-matrix-0-0-to-matrix-m-1-n-1">You are present at point ‘A’ which is the top-left cell of an M X N matrix, your destination is point ‘B’, which is the bottom-right cell of the same matrix. Your task is to find the total number of unique paths from point ‘A’ to point ‘B’.In other words, you will be given the dimensions of the matrix as integers ‘M’ and ‘N’, your task is to find the total number of unique paths from the cell MATRIX[0][0] to MATRIX[&#39;M&#39; - 1][&#39;N&#39; - 1].</h4>

<h4 id="to-traverse-in-the-matrix-you-can-either-move-right-or-down-at-each-step-for-example-in-a-given-point-matrix-i-j-you-can-move-to-either-matrix-i-1-j-or-matrix-i-j-1">To traverse in the matrix, you can either move Right or Down at each step. For example in a given point MATRIX[i] [j], you can move to either MATRIX[i + 1][j] or MATRIX[i][j + 1].</h4>

<h5 id="input-format">Input Format:</h5>

<pre><code>The first line of input contains an integer &#39;T&#39; representing the number of the test case. 

The first and the only line of each test case contains two space-separated integers ‘M’ and ‘N’, denoting the number of rows and number of columns of the matrix respectively. 
</code></pre>

<h5 id="output-format">Output Format:</h5>

<pre><code>For every test case, return a single integer, which is the total number of unique paths for traveling from top-left to bottom-right cells of the matrix.

The output of each test case is printed in a separate line.
</code></pre>

<h5 id="note">Note:</h5>

<pre><code>You don’t have to print anything, it has already been taken care of. Just implement the given function. 
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 ≤ T ≤ 100
1 ≤ M ≤ 15
1 ≤ N ≤ 15

Where ‘M’ is the number of rows and ‘N’ is the number of columns in the matrix. 

Time limit: 1 sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>2
2 2
1 1
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>2
1
</code></pre>

<h5 id="explanation-of-sample-output-1">Explanation of Sample Output 1:</h5>

<pre><code>In test case 1, we are given a 2 x 2 matrix, to move from matrix[0][0] to matrix[1][1] we have the following possible paths.

Path 1 = (0, 0) -&gt; (0, 1) -&gt; (1, 1)
Path 2 = (0, 0) -&gt; (1, 0) -&gt; (1, 1)

Hence a total of 2 paths are available, so the output is 2.

In test case 2, we are given a 1 x 1 matrix, hence we just have a single cell which is both the starting and ending point. Hence the output is 1.
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>2
3 2
1 6
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>3
1
</code></pre>

<h5 id="explanation-of-sample-output-2">Explanation of Sample Output 2:</h5>

<pre><code>In test case 1, we are given a 3 x 2 matrix, to move from matrix[0][0] to matrix[2][1] we have the following possible paths.

Path 1 = (0, 0) -&gt; (0, 1) -&gt; (1, 1) -&gt; (2, 1)
Path 2 = (0, 0) -&gt; (1, 0) -&gt; (2, 0) -&gt; (2, 1)
Path 3 =  (0, 0) -&gt; (1, 0) -&gt; (1, 1) -&gt; (2, 1)

Hence a total of 3 paths are available, so the output is 3.

In test case 2, we are given a 1 x 6 matrix, hence we just have a single row to traverse and thus total path will be 1.
</code></pre>
