<h2><a href="https://www.naukri.com/code360/problems/median-of-two-sorted-arrays_985294" target="_blank" rel="noopener noreferrer">Median of two sorted arrays</a></h2>

| | |
|---|---|
| **Difficulty** | Hard |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/median-of-two-sorted-arrays_985294) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="given-two-sorted-arrays-a-and-b-of-size-n-and-m-respectively">Given two sorted arrays <em><strong>&#39;a&#39;</strong></em> and <em><strong>&#39;b&#39;</strong></em> of size <em><strong>&#39;n&#39;</strong></em> and <em><strong>&#39;m&#39;</strong></em> respectively.</h4>

<p><br/></p>

<h4 id="find-the-median-of-the-two-sorted-arrays">Find the median of the two sorted arrays.</h4>

<p><br/></p>

<h4 id="median-is-defined-as-the-middle-value-of-a-sorted-list-of-numbers-in-case-the-length-of-list-is-even-median-is-the-average-of-the-two-middle-elements">Median is defined as the middle value of a sorted list of numbers. In case the length of list is even, median is the average of the two middle elements.</h4>

<p><br/></p>

<h4 id="the-expected-time-complexity-is-o-min-logn-logm-where-n-and-m-are-the-sizes-of-arrays-a-and-b-respectively-and-the-expected-space-complexity-is-o-1">The expected time complexity is <em><strong>O(min(logn, logm))</strong></em>, where &#39;n&#39; and &#39;m&#39; are the sizes of arrays &#39;a&#39; and &#39;b&#39;, respectively, and the expected space complexity is <em><strong>O(1)</strong></em>.</h4>

<p><br /></p>

<h5 id="example">Example:</h5>

<pre><code>Input: &#39;a&#39; = [2, 4, 6] and &#39;b&#39; = [1, 3, 5]

Output: 3.5

Explanation: The array after merging &#39;a&#39; and &#39;b&#39; will be { 1, 2, 3, 4, 5, 6 }. Here two medians are 3 and 4. So the median will be the average of 3 and 4, which is 3.5.
</code></pre>

<h5 id="input-format">Input format:</h5>

<pre><code>The first line contains two space-separated integers ‘n’ and ‘m’ representing the sizes of the two arrays.

The second line contains &#39;n&#39; space-separated integers representing the elements of the first array.

The third line contains &#39;m&#39; space-separated integers representing the elements of the second array.
</code></pre>

<p><br/></p>

<h5 id="output-format">Output format :</h5>

<pre><code>Print a single line containing a single value denoting the median of the combined array.
</code></pre>

<h5 id="note">Note:</h5>

<pre><code>You do not need to print anything, it has already been taken care of. Just implement the given function and return the median of the two arrays.
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>3 3
2 4 6
1 3 5
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>3.5
</code></pre>

<h5 id="explanation-of-sample-input-1">Explanation of Sample Input 1 :</h5>

<pre><code>The array after merging &#39;a&#39; and &#39;b&#39; will be { 1, 2, 3, 4, 5, 6 }. 
Here two medians are 3 and 4. So the median will be the average of 3 and 4, which is 3.5.
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>3 2
2 4 6
1 3  
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>3
</code></pre>

<h5 id="explanation-of-sample-input-2">Explanation of Sample Input 2 :</h5>

<pre><code>The array after merging &#39;a&#39; and &#39;b&#39; will be { 1, 2, 3, 4, 6 }. 
The median is 3.
</code></pre>

<h5 id="sample-input-3">Sample Input 3:</h5>

<pre><code>3 3
1 2 2
2 4 4
</code></pre>

<h5 id="sample-output-3">Sample Output 3:</h5>

<pre><code>2.0
</code></pre>

<h5 id="explanation-of-sample-input-3">Explanation of Sample Input 3 :</h5>

<pre><code>The array after merging &#39;a&#39; and &#39;b&#39; will be { 1, 2, 2, 2, 4, 4 }. 
Here two medians are 2 and 2. So the median will be the average of 2 and 2, which is 2.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= &#39;n&#39; &lt;= 10 ^ 6
1 &lt;= &#39;m&#39; &lt;= 10 ^ 6
1 &lt;= &#39;a[i]&#39; &lt;= 10 ^ 9
1 &lt;= &#39;b[i]&#39; &lt;= 10 ^ 9

Time limit: 1 sec.
</code></pre>
