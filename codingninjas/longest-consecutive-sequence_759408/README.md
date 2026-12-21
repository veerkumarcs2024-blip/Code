<h2><a href="https://www.naukri.com/code360/problems/longest-consecutive-sequence_759408" target="_blank" rel="noopener noreferrer">Longest Consecutive Sequence</a></h2>

| | |
|---|---|
| **Difficulty** | Medium |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/longest-consecutive-sequence_759408) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-are-given-an-unsorted-array-list-arr-of-n-integers-your-task-is-to-return-the-length-of-the-longest-consecutive-sequence">You are given an unsorted array/list &#39;ARR&#39; of &#39;N&#39;  integers. Your task is to return the length of the longest consecutive sequence.</h4>

<h4 id="the-consecutive-sequence-is-in-the-form-num-num-1-num-2-num-l-where-num-is-the-starting-integer-of-the-sequence-and-l-1-is-the-length-of-the-sequence">The consecutive sequence is in the form [&#39;NUM&#39;, &#39;NUM&#39; + 1, &#39;NUM&#39; + 2, ..., &#39;NUM&#39; + L] where &#39;NUM&#39; is the starting integer of the sequence and &#39;L&#39; + 1 is the length of the sequence.</h4>

<h4 id="note">Note:</h4>

<pre><code>If there are any duplicates in the given array we will count only one of them in the consecutive sequence.
</code></pre>

<h5 id="for-example">For example-</h5>

<pre><code>For the given &#39;ARR&#39; [9,5,4,9,10,10,6].

Output = 3
The longest consecutive sequence is [4,5,6].
</code></pre>

<h5 id="follow-up">Follow Up:</h5>

<pre><code>Can you solve this in O(N) time and O(N) space complexity?
</code></pre>

<h5 id="input-format">Input format :</h5>

<pre><code>The first line of input contains a single integer &#39;T&#39;, representing the number of test cases or queries to be run. Then the &#39;T&#39; test cases follow.

The first line of each test case contains integer &#39;N&#39; denoting the size of the array.

The second line of each test case contains &#39;N&#39; single space-separated integers, elements of the array.  
</code></pre>

<h5 id="output-format">Output format :</h5>

<pre><code>For each test case, print an integer in a single line that represents the length of the longest consecutive sequence.
</code></pre>

<h5 id="note">Note :</h5>

<pre><code>You are not required to print the expected output; it has already been taken care of. Just implement the function. 
</code></pre>

<h5 id="constraints">Constraints :</h5>

<pre><code>1 &lt;= T &lt;= 10
1 &lt;= N &lt;= 10^5
-10^9 &lt;= ARR[i] &lt;= 10^9

Time Limit: 1 sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1 :</h5>

<pre><code>1 
5
33 20 34 30 35
</code></pre>

<h5 id="sample-output-1">Sample Output 1 :</h5>

<pre><code>3
</code></pre>

<h5 id="explanation-to-sample-input-1">Explanation to Sample Input 1 :</h5>

<pre><code>The longest consecutive sequence is [33, 34, 35].
</code></pre>

<h5 id="sample-input-2">Sample Input 2 :</h5>

<pre><code>1
7
1 9 3 10 4 20 2    
</code></pre>

<h5 id="sample-output-2">Sample Output 2 :</h5>

<pre><code>4
</code></pre>

<h5 id="explanation-to-sample-input-2">Explanation to Sample Input 2 :</h5>

<pre><code>The consecutive sequence is in the form [&#39;NUM&#39;, &#39;NUM&#39; + 1, &#39;NUM&#39; + 2,...,&#39;NUM&#39; + &#39;L&#39;]. So in the given array, the longest consecutive sequence is [1,2,3,4] where &#39;NUM&#39; = 1 and &#39;L&#39; = 3. And the length of the sequence will be &#39;L&#39; + 1 = 4.
</code></pre>
