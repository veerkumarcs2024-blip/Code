<h2><a href="https://www.naukri.com/code360/problems/pascal-s-triangle_1089580" target="_blank" rel="noopener noreferrer">Pascal's Triangle</a></h2>

| | |
|---|---|
| **Difficulty** | Easy |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/pascal-s-triangle_1089580) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-are-given-an-integer-n-your-task-is-to-return-a-2-d-arraylist-containing-the-pascal-s-triangle-till-the-row-n">You are given an integer N. Your task is to return a 2-D ArrayList containing the pascal’s triangle till the row N.</h4>

<h4 id="a-pascals-triangle-is-a-triangular-array-constructed-by-summing-adjacent-elements-in-preceding-rows-pascals-triangle-contains-the-values-of-the-binomial-coefficient-for-example-in-the-figure-below">A Pascal&#39;s triangle is a triangular array constructed by summing adjacent elements in preceding rows. Pascal&#39;s triangle contains the values of the binomial coefficient. For example in the figure below.</h4>

<p><img src="https://files.codingninjas.in/image1-7089.png" alt=""></p>

<h4 id="for-example-given-integer-n-4-then-you-have-to-print">For example, given integer N= 4 then you have to print.</h4>

<pre><code>1  
1 1 
1 2 1 
1 3 3 1

Here for the third row, you will see that the second element is the summation of the above two-row elements i.e. 2=1+1, and similarly for row three 3 = 1+2 and 3 = 1+2.
</code></pre>

<h5 id="input-format">Input format :</h5>

<pre><code>The first line of input contains an integer ‘T’ denoting the number of test cases.
The first line of each test case contains a single integer N denoting the row till which you have to print the pascal’s triangle.
</code></pre>

<h5 id="output-format">Output format :</h5>

<pre><code>For each test case, return the 2-D array/list containing the pascal’s triangle till the row N.
</code></pre>

<h5 id="note">Note:</h5>

<pre><code>You do not need to print anything; it has already been taken care of. Just implement the given function.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= T &lt;= 40
1 &lt;= N &lt;= 50

Time Limit: 1 sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1 :</h5>

<pre><code>3
1
2
3
</code></pre>

<h5 id="sample-output-1">Sample Output 1 :</h5>

<pre><code>1
1 
1 1 
1 
1 1 
1 2 1 
</code></pre>

<h5 id="explanation-of-the-sample-input-1">Explanation of The Sample Input 1:</h5>

<pre><code>For the first test case:
The given integer N = 1 you have to print the triangle till row 1 so you just have to output 1.

For the second test case:
The given integer N = 2 you have to print the triangle till row 2 so you have to output 
1
1 1

For the third test case
The given integer N = 3 you have to print the triangle till row 3 so you have to output 
1
1 1
1 2 1
</code></pre>

<h5 id="sample-input-2">Sample Input 2 :</h5>

<pre><code>3
4
5
6
</code></pre>

<h5 id="sample-output-2">Sample Output 2 :</h5>

<pre><code>1 
1 1 
1 2 1
1 3 3 1 
1 
1 1 
1 2 1 
1 3 3 1 
1 4 6 4 1
1 
1 1 
1 2 1 
1 3 3 1 
1 4 6 4 1
1 5 10 10 5 1
</code></pre>
