package com.application.rough;

public class RoughXPath {

	public static void main(String[] args) {
		
		//Syntax of XPath:
		
		//htmltag[@attribute = 'value']
		
		//htmltag[@attribute = 'value' and @attribute, 'value']
		
		//htmltag[text() = 'value of the text']
		
		//htmltag[text(), 'value of the text']
		
		//htmltag[@attribute = 'value' and @attribute, 'value' and text() = 'value of the text']
		
		//htmltag[contains(text(), 'value of the text')]
		
		//htmltag[contains(@attribute = 'value' and text(), 'value of the text')]
		
		//htmltag[starts-with(@attribute = 'value' and @attribute, 'value')]
		
		//htmltag[ends-with(@attribute = 'value')]
		
		//Note: If Attribute is used then try to use Id, Name, Class
		// If Text is used then try to use Link, Link text, Partial Link Text
				
		
		
		//Dynamic/Relative XPath:
		/*
		 * following
		 * preceding
		 * following-sibling
		 * preceding-sibling
		 * ancestor
		 * descendant
		 * child
		 * parent
		 * 
		 */
				

	}

}
