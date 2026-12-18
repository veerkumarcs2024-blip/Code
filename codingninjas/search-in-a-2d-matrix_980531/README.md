<h2><a href="https://www.naukri.com/code360/problems/search-in-a-2d-matrix_980531" target="_blank" rel="noopener noreferrer">Search In A 2D Matrix</a></h2>

| | |
|---|---|
| **Difficulty** | Easy |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/search-in-a-2d-matrix_980531) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-have-been-given-a-2-d-array-mat-of-size-m-x-n-where-m-and-n-denote-the-number-of-rows-and-columns-respectively-the-elements-of-each-row-are-sorted-in-non-decreasing-order">You have been given a 2-D array <strong><em>&#39;mat&#39;</strong></em> of size <strong><em>&#39;M x N&#39;</strong></em> where &#39;M&#39; and &#39;N&#39; denote the number of rows and columns, respectively. The elements of each row are sorted in non-decreasing order.</h4>

<p><br></p>

<h4 id="moreover-the-first-element-of-a-row-is-greater-than-the-last-element-of-the-previous-row-if-it-exists">Moreover, the first element of a row is greater than the last element of the previous row (if it exists).</h4>

<p><br></p>

<h4 id="you-are-given-an-integer-target-and-your-task-is-to-find-if-it-exists-in-the-given-mat-or-not">You are given an integer <strong><em>‘target’</strong></em>, and your task is to find if it exists in the given &#39;mat&#39; or not.</h4>

<p><br></p>

<h5 id="example">Example:</h5>

<pre><code>Input: ‘M’ = 3, &#39;N&#39; = 4, ‘mat’ = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12]], ‘target’ = 8

Output: true

Explanation: The output should be true as &#39;8&#39; exists in the matrix.
</code></pre>

<h5 id="input-format">Input Format :</h5>

<pre><code>The first line contains three space-separated integers &#39;M&#39;, &#39;N&#39;, and ‘target’ where &#39;M&#39; and &#39;N&#39; denote the number of rows and columns of the &#39;mat&#39;, respectively, and ‘target’ is the integer to be found.

From the second line, the next &#39;M&#39; lines represent the rows of the &#39;mat&#39;. Every row contains &#39;N&#39; single space-separated integers.
</code></pre>

<h5 id="output-format">Output Format :</h5>

<pre><code>Return &#39;true&#39; if ‘target’ is present in the &#39;mat&#39;; else, return &#39;false&#39;.
</code></pre>

<h5 id="note">Note :</h5>

<pre><code>You do not need to print anything. It has already been taken care of. Just implement the function.
</code></pre>

<h5 id="follow-up">Follow-Up:</h5>

<pre><code>Can you solve this problem in less than O(M*N) time complexity?
</code></pre>


<h5 id="sample-input-1">Sample Input 1 :</h5>

<pre><code>3 4 8
1 2 3 4
5 6 7 8
9 10 11 12
</code></pre>

<h5 id="sample-output-1">Sample Output 1 :</h5>

<pre><code>true
</code></pre>

<h5 id="explanation-for-sample-input-1">Explanation For Sample Input 1 :</h5>

<pre><code>The ‘target’  = 8 exists in the &#39;mat&#39; at index (1, 3).
</code></pre>

<h5 id="sample-input-2">Sample Input 2 :</h5>

<pre><code>3 3 78
1 2 4 
6 7 8
9 10 34
</code></pre>

<h5 id="sample-output-2">Sample Output 2 :</h5>

<pre><code>false
</code></pre>

<h5 id="explanation-for-sample-input-2">Explanation For Sample Input 2 :</h5>

<pre><code>The ‘target&#39; = 78 does not exist in the &#39;mat&#39;. Therefore in the output, we see &#39;false&#39;.
</code></pre>

<h5 id="constraints">Constraints :</h5>

<pre><code>1 &lt;= N &lt;= 50
1 &lt;= M &lt;= 50
-10^5 &lt;= mat[i], target &lt;= 10^5

Time Limit: 1 sec
</code></pre>
