<h2><a href="https://www.naukri.com/code360/problems/majority-element_842495" target="_blank" rel="noopener noreferrer">Majority element</a></h2>

| | |
|---|---|
| **Difficulty** | Easy |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/majority-element_842495) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-have-been-given-an-array-list-arr-consisting-of-n-integers-your-task-is-to-find-the-majority-element-in-the-array-if-there-is-no-majority-element-present-print-1">You have been given an array/list &#39;ARR&#39; consisting of &#39;N&#39; integers. Your task is to find the majority element in the array. If there is no majority element present, print -1.</h4>

<h5 id="note">Note:</h5>

<pre><code>A majority element is an element that occurs more than floor(&#39;N&#39; / 2) times in the array.
</code></pre>

<h5 id="input-format">Input Format:</h5>

<pre><code>The first line of input contains an integer &#39;T&#39; representing the number of test cases.

The first line of each test case contains a single positive integer ‘N’ representing the size of the array/list.

The second line of each test case contains ‘N’ single space-separated integers representing the array elements of &#39;ARR&#39;.
</code></pre>

<h5 id="output-format">Output Format :</h5>

<pre><code>For each test case, print an integer denoting the majority element present in the array. Print-1 in case of no majority element.
</code></pre>

<h5 id="note">Note :</h5>

<pre><code>You don&#39;t need to print the output, it has already been taken care of. Just implement the given function.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= T &lt;= 100
1 &lt;= N &lt;= 5 * 10^3
-10^5 &lt;= ARR[i] &lt;= 10^5

Where &#39;ARR[i]&#39; denotes the element at the &#39;i&#39;th index in the array/list &#39;ARR&#39;.

Time limit: 1 sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>2
5
2 3 9 2 2
4
8 5 1 9 
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>2
-1
</code></pre>

<h4 id="explanation-of-sample-output-1">Explanation of Sample Output 1:</h4>

<pre><code>In test case 1, frequencies of occurrences of different elements are:

2 → 3 times
3 → 1 time
9 → 1 time

As 2 occurs more than floor(5/2) (i.e. floor(2.5) = 2) times, it is the majority element.

In test case 2, frequencies of occurrences of different elements are:

8 → 1 time
5 → 1 time
1 → 1 time
9 → 1 time

As no element occurs more than floor(4/2) = 2 times. Thus No majority element is present.
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>2
7
8 8 8 8 8 9 1 
4
2 2 3 3
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>8
-1
</code></pre>

<h5 id="explanation-of-sample-output-2">Explanation of Sample Output 2:</h5>

<pre><code>In test case 1, frequencies of occurrences of different elements are:

8 → 5 times
9 → 1 time
1 → 1 time

As 8 occurs more than floor(7/2) (i.e. floor(3.5) = 3) times, it is the majority element.

In test case 2, frequencies of occurrences of different elements are:

2 → 2 times
3 → 2 times

As no element occurs more than floor(4/2) = 2 times. Thus No majority element is present.
</code></pre>
