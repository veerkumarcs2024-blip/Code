<h2><a href="https://www.naukri.com/code360/problems/unique-element-in-sorted-array_1112654" target="_blank" rel="noopener noreferrer">Single Element in a Sorted Array</a></h2>

| | |
|---|---|
| **Difficulty** | Easy |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/unique-element-in-sorted-array_1112654) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-are-given-a-sorted-array-arr-of-n-numbers-such-that-every-number-occurred-twice-in-the-array-except-one-which-appears-only-once">You are given a sorted array <em><strong>‘arr’</strong></em> of <em><strong>‘n’</strong></em> numbers such that every number occurred twice in the array except one, which appears only once.</h4>

<p><br/></p>

<h4 id="return-the-number-that-appears-once">Return the number that appears once.</h4>

<p><br/></p>

<h5 id="example">Example:</h5>

<pre><code>Input: &#39;arr&#39; = [1,1,2,2,4,5,5]

Output: 4 

Explanation: 
Number 4 only appears once the array.
</code></pre>

<p><br/></p>

<h5 id="note">Note :</h5>

<pre><code>Exactly one number in the array &#39;arr&#39; appears once.
</code></pre>

<p><br></p>

<h5 id="input-format">Input Format :</h5>

<pre><code>The first line contains a single integer ‘n’, representing the total number of elements present in the array &#39;arr&#39;.
The next line contains ‘n’ single-spaced elements, representing the elements of the array &#39;arr&#39;.
</code></pre>

<p><br/></p>

<h5 id="output-format">Output Format :</h5>

<pre><code>The only line contains the integer denoting the number that appears once in the array.
</code></pre>

<p><br/></p>

<p>##### Note :
    You do not need to print anything, it has already been taken care of. Just implement the given function.</p>


<h5 id="sample-input-1">Sample Input 1 :</h5>

<pre><code>5 
1 1 3 5 5 
</code></pre>

<p><br/></p>

<h5 id="sample-output-1">Sample Output 1 :</h5>

<pre><code>3 
</code></pre>

<p><br/></p>

<h5 id="explanation-of-sample-input-1">Explanation of Sample Input 1 :</h5>

<pre><code>Given array is [1, 1, 3, 5, 5]    
Here, 3 occurs once in the array. So, the answer is 3.
</code></pre>

<p><br/></p>

<h5 id="sample-input-2">Sample Input 2 :</h5>

<pre><code>5
1 1 4 4 15
</code></pre>

<p><br/></p>

<h5 id="sample-output-2">Sample Output 2 :</h5>

<pre><code>15
</code></pre>

<p><br/></p>

<h5 id="explanation-of-sample-input-2">Explanation of Sample Input 2 :</h5>

<pre><code>The array is [1, 1, 4, 4, 15].    
Here, 15 occurs once in the array. So, the answer is 15.
</code></pre>

<p><br/></p>

<h5 id="expected-time-complexity">Expected Time Complexity:</h5>

<pre><code>Try to solve this in O(log(n)).
</code></pre>

<p><br/></p>

<h5 id="constraints">Constraints :</h5>

<pre><code>1 &lt;= n &lt;= 10^5
0 &lt;= arr[i] &lt;= 10^9

Time Limit: 1 sec
</code></pre>
