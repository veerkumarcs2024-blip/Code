<h2><a href="https://www.naukri.com/code360/problems/search-in-rotated-sorted-array_630450" target="_blank" rel="noopener noreferrer">Search In Rotated Sorted Array</a></h2>

| | |
|---|---|
| **Difficulty** | Medium |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/search-in-rotated-sorted-array_630450) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="aahad-and-harshit-always-have-fun-by-solving-problems-harshit-took-a-sorted-array-consisting-of-distinct-integers-and-rotated-it-clockwise-by-an-unknown-amount-for-example-he-took-a-sorted-array-1-2-3-4-5-and-if-he-rotates-it-by-2-then-the-array-becomes-4-5-1-2-3">Aahad and Harshit always have fun by solving problems. Harshit took a sorted array consisting of distinct integers and rotated it clockwise by an unknown amount. For example, he took a sorted array = [1, 2, 3, 4, 5] and if he rotates it by 2, then the array becomes: [4, 5, 1, 2, 3].</h4>

<h4 id="after-rotating-a-sorted-array-aahad-needs-to-answer-q-queries-asked-by-harshit-each-of-them-is-described-by-one-integer-q-i-which-harshit-wanted-him-to-search-in-the-array-for-each-query-if-he-found-it-he-had-to-shout-the-index-of-the-number-otherwise-he-had-to-shout-1">After rotating a sorted array, Aahad needs to answer Q queries asked by Harshit, each of them is described by one integer Q[i]. which Harshit wanted him to search in the array. For each query, if he found it, he had to shout the index of the number, otherwise, he had to shout -1.</h4>

<h4 id="for-each-query-you-have-to-complete-the-given-method-where-key-denotes-q-i-if-the-key-exists-in-the-array-return-the-index-of-the-key-otherwise-return-1">For each query, you have to complete the given method where &#39;key&#39; denotes Q[i]. If the key exists in the array, return the index of the &#39;key&#39;, otherwise, return -1.</h4>

<h4 id="note">Note:</h4>

<pre><code>Can you solve each query in O(logN) ?
</code></pre>

<h5 id="input-format">Input Format:</h5>

<pre><code>The first line of input contains the size of the array: N

The second line contains N single space-separated integers: A[i].

The third line of input contains the number of queries: Q

The next Q lines of input contain: the number which Harshit wants Aahad to search: Q[i]
</code></pre>

<h5 id="output-format">Output Format:</h5>

<pre><code>For each test case, print the index of the number if found, otherwise -1.

Output for every test case will be printed in a separate line.
</code></pre>

<h5 id="note">Note:</h5>

<pre><code>You are not required to explicitly print the expected output, just return it and printing has already been taken care of.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= N &lt;= 10^6
-10^9 &lt;= A[i] &lt;= 10^9
1 &lt;= Q &lt;= 10^5
-10^9 &lt;= Q[i] &lt;= 10^9

Time Limit: 1sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>4
2 5 -3 0
2
5
1
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>1
-1
</code></pre>

<h5 id="explanation-for-sample-input-1">Explanation For Sample Input 1:</h5>

<pre><code>In the 1st test case, 5 is found at index 1

In the 2nd test case, 1 is not found in the array, hence return -1.
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>5
100 -2 6 10 11
2
100
6
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>0
2
</code></pre>
