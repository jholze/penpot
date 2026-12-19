;; This Source Code Form is subject to the terms of the Mozilla Public
;; License, v. 2.0. If a copy of the MPL was not distributed with this
;; file, You can obtain one at http://mozilla.org/MPL/2.0/.
;;
;; Copyright (c) KALEIDOS SUBSIDIARY SL

(ns frontend-tests.ui.comments-reply-state-test
  (:require
   [app.main.ui.comments :as cmt]
   [cljs.test :as t :include-macros true]))

(t/deftest thread-without-replies
  (t/testing "a lone comment has no reply state, read or unread"
    (t/is (= :none (cmt/thread-reply-state {:count-comments 1
                                            :count-unread-comments 0})))
    (t/is (= :none (cmt/thread-reply-state {:count-comments 1
                                            :count-unread-comments 1}))))
  (t/testing "missing counters are treated as zero"
    (t/is (= :none (cmt/thread-reply-state {})))))

(t/deftest thread-with-read-replies
  (t/is (= :replied (cmt/thread-reply-state {:count-comments 2
                                             :count-unread-comments 0})))
  (t/is (= :replied (cmt/thread-reply-state {:count-comments 5
                                             :count-unread-comments 0}))))

(t/deftest thread-with-unread-replies
  (t/testing "some replies are unread"
    (t/is (= :unread (cmt/thread-reply-state {:count-comments 3
                                              :count-unread-comments 1}))))
  (t/testing "the whole thread is unread, so its replies are too"
    (t/is (= :unread (cmt/thread-reply-state {:count-comments 3
                                              :count-unread-comments 3})))
    (t/is (= :unread (cmt/thread-reply-state {:count-comments 2
                                              :count-unread-comments 2})))))

(t/deftest resolved-thread
  (t/testing "a resolved thread never shows a reply state"
    (t/is (= :none (cmt/thread-reply-state {:count-comments 4
                                            :count-unread-comments 2
                                            :is-resolved true})))))
