package com.inovative.taxgap.rules;

import com.inovative.taxgap.entity.Transaction;

public interface Rule {

    boolean execute(Transaction transaction);

    String getRuleName();

	String getMessage();

}
